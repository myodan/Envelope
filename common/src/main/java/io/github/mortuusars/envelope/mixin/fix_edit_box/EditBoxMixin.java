package io.github.mortuusars.envelope.mixin.fix_edit_box;

import io.github.mortuusars.envelope.client.gui.screen.AddressTagScreen;
import io.github.mortuusars.mortaar.client.Minecrft;
import net.minecraft.client.gui.components.EditBox;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(EditBox.class)
public abstract class EditBoxMixin {

    // I hope no-one will try to do modify the same constant, because it will most likely crash.
    // But I don't see other easy ways to change the color.
    @ModifyConstant(method = "renderWidget", constant = @Constant(intValue = 0xFF808080))
    private int onRenderWidget(int constant) {
        if (Minecrft.get().screen instanceof AddressTagScreen addressTagScreen) {
            return addressTagScreen.getSuggestionTextColor();
        }
        return constant;
    }
}