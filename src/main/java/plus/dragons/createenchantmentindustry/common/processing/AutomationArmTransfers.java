package plus.dragons.createenchantmentindustry.common.processing;

import com.zurrtum.create.infrastructure.items.ContainerExtension.CountFunc;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import net.fabricmc.fabric.api.transfer.v1.transaction.Transaction;
import net.fabricmc.fabric.api.transfer.v1.transaction.TransactionContext;
import net.minecraft.world.item.ItemStack;

/** Adapts transactional item handling to Create Fly's mechanical arm, which works in item counts. */
public final class AutomationArmTransfers {
    private AutomationArmTransfers() {}

    /**
     * @param inserter  returns what is left over, or a different item to hand back (an emptied fuel container)
     * @param leftovers receives that different item when the transfer is real
     * @return how many of the offered items were taken
     */
    public static int insert(
            ItemStack stack,
            int count,
            boolean simulate,
            BiFunction<ItemStack, TransactionContext, ItemStack> inserter,
            Consumer<ItemStack> leftovers) {
        try (Transaction transaction = Transaction.openOuter()) {
            ItemStack remainder = inserter.apply(stack.copyWithCount(count), transaction);
            int accepted = count;
            boolean handBack = false;
            if (!remainder.isEmpty()) {
                if (ItemStack.isSameItemSameComponents(remainder, stack)) {
                    accepted = count - remainder.getCount();
                } else {
                    handBack = true;
                }
            }
            if (!simulate && accepted > 0) {
                transaction.commit();
                if (handBack) {
                    leftovers.accept(remainder);
                }
            }
            return accepted;
        }
    }

    public static ItemStack peek(BiFunction<Integer, TransactionContext, ItemStack> extractor) {
        try (Transaction transaction = Transaction.openOuter()) {
            return extractor.apply(64, transaction).copy();
        }
    }

    public static ItemStack extract(CountFunc func, BiFunction<Integer, TransactionContext, ItemStack> extractor) {
        ItemStack available = peek(extractor);
        if (available.isEmpty()) {
            return ItemStack.EMPTY;
        }
        int count = available.getCount();
        int taken = count - Math.max(0, func.compute(available, count));
        if (taken <= 0) {
            return ItemStack.EMPTY;
        }
        try (Transaction transaction = Transaction.openOuter()) {
            ItemStack extracted = extractor.apply(taken, transaction);
            transaction.commit();
            return extracted;
        }
    }
}
