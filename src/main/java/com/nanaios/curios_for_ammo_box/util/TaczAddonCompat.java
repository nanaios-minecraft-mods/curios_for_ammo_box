package com.nanaios.curios_for_ammo_box.util;

import net.neoforged.fml.ModList;

/**
 * TACZ-addon (taczaddon) との互換処理。
 * <p>
 * NeoForge 1.21.1 の TACZ-addon 1.2.0 は、公式 tacz 1.2.0 の ClientAmmoCount.get の戻り値に、
 * Curios スロットにある弾薬と弾薬箱の弾薬数を自分で足す (ExtraAmmoCount.appendForOfficial)。
 */
public final class TaczAddonCompat {
    public static final String MOD_ID = "taczaddon";

    private static Boolean loaded;

    private TaczAddonCompat() {
    }

    /** TACZ-addon が読み込まれているか。 */
    public static boolean isLoaded() {
        if (loaded == null) {
            ModList modList = ModList.get();
            // まだ Mod の一覧ができていないときは、結果を覚えずに false を返す
            if (modList == null) return false;
            loaded = modList.isLoaded(MOD_ID);
        }
        return loaded;
    }
}
