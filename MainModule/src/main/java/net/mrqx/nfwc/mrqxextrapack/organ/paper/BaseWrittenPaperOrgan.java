package net.mrqx.nfwc.mrqxextrapack.organ.paper;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.RegistryObject;
import net.mrqx.nfwc.mrqxextrapack.init.MrqxOrganScores;
import net.mrqx.nfwc.mrqxextrapack.organ.BaseOrgan;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;
import net.tigereye.chestcavity.registration.CCOrganScores;

public abstract class BaseWrittenPaperOrgan extends BaseOrgan {
    public BaseWrittenPaperOrgan(RegistryObject<? extends Item> itemRegistryObject) {
        super(itemRegistryObject);
        this.addScore(MrqxOrganScores.HYDROALLERGENIC, 3)
            .addScore(CCOrganScores.FIRE_RESISTANT, -1);
        
        this.baseTooltip
            .addDefault(Component.translatable("tooltips.mrqx_extra_pack.paper_written.default.1").withStyle(ChatFormatting.GRAY));
        
        this.texturePathPrefix = "organs/paper/written/";
    }
    
    public static class OrganAppendixPaperWritten extends BaseWrittenPaperOrgan {
        public OrganAppendixPaperWritten() {
            super(MrqxItems.APPENDIX_PAPER_WRITTEN);
        }
    }
    
    public static class OrganHeartPaperWritten extends BaseWrittenPaperOrgan {
        public OrganHeartPaperWritten() {
            super(MrqxItems.HEART_PAPER_WRITTEN);
        }
    }
    
    public static class OrganIntestinePaperWritten extends BaseWrittenPaperOrgan {
        public OrganIntestinePaperWritten() {
            super(MrqxItems.INTESTINE_PAPER_WRITTEN);
        }
    }
    
    public static class OrganKidneyPaperWritten extends BaseWrittenPaperOrgan {
        public OrganKidneyPaperWritten() {
            super(MrqxItems.KIDNEY_PAPER_WRITTEN);
        }
    }
    
    public static class OrganLiverPaperWritten extends BaseWrittenPaperOrgan {
        public OrganLiverPaperWritten() {
            super(MrqxItems.LIVER_PAPER_WRITTEN);
        }
    }
    
    public static class OrganLungPaperWritten extends BaseWrittenPaperOrgan {
        public OrganLungPaperWritten() {
            super(MrqxItems.LUNG_PAPER_WRITTEN);
        }
    }
    
    public static class OrganMusclePaperWritten extends BaseWrittenPaperOrgan {
        public OrganMusclePaperWritten() {
            super(MrqxItems.MUSCLE_PAPER_WRITTEN);
        }
    }
    
    public static class OrganRibPaperWritten extends BaseWrittenPaperOrgan {
        public OrganRibPaperWritten() {
            super(MrqxItems.RIB_PAPER_WRITTEN);
        }
    }
    
    public static class OrganSpinePaperWritten extends BaseWrittenPaperOrgan {
        public OrganSpinePaperWritten() {
            super(MrqxItems.SPINE_PAPER_WRITTEN);
        }
    }
    
    public static class OrganSpleenPaperWritten extends BaseWrittenPaperOrgan {
        public OrganSpleenPaperWritten() {
            super(MrqxItems.SPLEEN_PAPER_WRITTEN);
        }
    }
    
    public static class OrganStomachPaperWritten extends BaseWrittenPaperOrgan {
        public OrganStomachPaperWritten() {
            super(MrqxItems.STOMACH_PAPER_WRITTEN);
        }
    }
}
