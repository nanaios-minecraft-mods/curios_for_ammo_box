package com.nanaios.curios_for_ammo_box.mixin.common;

import com.nanaios.curios_for_ammo_box.util.InventoryWithCurios;
import com.nanaios.curios_for_ammo_box.util.TaczAddonCompat;
import com.tacz.guns.client.gameplay.ClientAmmoCount;
import net.minecraft.world.entity.player.Inventory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(value = ClientAmmoCount.class,remap = false)
public class MixinGunHudOverlay {

    @ModifyVariable(
            method = "get",
            at = @At("STORE"),
            name = "inventory"
    )
    private static Inventory mixinHandleInventoryAmmo(Inventory inventory) {
        // TACZ-addon 1.2.0 は Curios スロットの弾薬を戻り値に自分で足すので、ここでも包むと二重に数えてしまう
        if (TaczAddonCompat.isLoaded()) {
            return inventory;
        }
        return new InventoryWithCurios(inventory);
    }
}
