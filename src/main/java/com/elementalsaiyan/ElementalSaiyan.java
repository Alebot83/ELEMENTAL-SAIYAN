
package com.elementalsaiyan;

import com.mojang.logging.LogUtils;
import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;

@Mod(ElementalSaiyan.MOD_ID)
public class ElementalSaiyan {

    public static final String MOD_ID = "elementalsaiyan";
    public static final Logger LOGGER = LogUtils.getLogger();

    public ElementalSaiyan() {
        LOGGER.info("ELEMENTAL SAIYAN iniciado correctamente!");
        LOGGER.info("Sistemas de agua y Saiyan preparados.");
    }
}
