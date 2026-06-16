package net.mrqx.nfwc.mrqxextrapack.organ.paper;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.RegistryObject;
import net.mrqx.nfwc.mrqxextrapack.init.MrqxKeyWords;
import net.mrqx.nfwc.mrqxextrapack.init.MrqxOrganScores;
import net.mrqx.nfwc.mrqxextrapack.init.js.JsOrganScores;
import net.mrqx.nfwc.mrqxextrapack.init.js.KeyWords;
import net.mrqx.nfwc.mrqxextrapack.organ.BaseOrgan;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;
import net.mrqx.nfwc.mrqxextrapack.util.Directions;
import net.mrqx.nfwc.mrqxextrapack.util.js.CallableConverter;
import net.tigereye.chestcavity.registration.CCOrganScores;

import java.util.HashSet;
import java.util.Set;

public abstract class BasePaperOrgan extends BaseOrgan {
    public final RegistryObject<? extends Item> writtenItem;
    protected int[][] writeDirectionOffset = new int[0][];
    protected final Set<ResourceLocation> writableOrganScore = new HashSet<>();
    
    public BasePaperOrgan(RegistryObject<? extends Item> itemRegistryObject, RegistryObject<? extends Item> writtenItem) {
        super(itemRegistryObject);
        this.writtenItem = writtenItem;
        this.addScore(MrqxOrganScores.HYDROALLERGENIC, 3)
            .addScore(CCOrganScores.FIRE_RESISTANT, -1);
        
        this.baseTooltip
            .addAlt(CallableConverter.toCallable((args -> {
                return Component.translatable("tooltips.mrqx_extra_pack.paper.alt.1", MrqxKeyWords.createItemComponent(MrqxItems.DIVINE_PEN.get()).withStyle(ChatFormatting.GOLD));
            })))
            .addAlt(CallableConverter.toCallable((args -> {
                return getWritableOrganScoreComponent(this);
            })))
            .addAlt(CallableConverter.toCallable((args -> {
                return getWriteDirectionOffsetComponent(this);
            })));
        
        this.texturePathPrefix = "organs/paper/paper/";
    }
    
    public int[][] getWriteDirectionOffset() {
        return this.writeDirectionOffset;
    }
    
    public Set<ResourceLocation> getWritableOrganScore() {
        return writableOrganScore;
    }
    
    public static Component getWritableOrganScoreComponent(BasePaperOrgan organ) {
        MutableComponent base = Component.empty();
        organ.getWritableOrganScore().forEach(score -> base.append(KeyWords.fromOrganScore(score)).append(" "));
        return Component.translatable("tooltips.mrqx_extra_pack.paper.alt.2", base);
    }
    
    public static Component getWriteDirectionOffsetComponent(BasePaperOrgan organ) {
        MutableComponent base = Component.empty();
        for (int[] ints : organ.getWriteDirectionOffset()) {
            base.append(Component.translatable("tooltips.mrqx_extra_pack.direction." + ints[0] + "." + ints[1])).append(" ");
        }
        return Component.translatable("tooltips.mrqx_extra_pack.paper.alt.3", base);
    }
    
    public static class OrganAppendixPaper extends BasePaperOrgan {
        public OrganAppendixPaper() {
            super(MrqxItems.APPENDIX_PAPER, MrqxItems.APPENDIX_PAPER_WRITTEN);
            this.addScore(CCOrganScores.LUCK, 0.5);
            this.writableOrganScore.add(CCOrganScores.LUCK);
            this.writableOrganScore.add(CCOrganScores.FIRE_RESISTANT);
            this.writeDirectionOffset = Directions.FOUR_DIAGONAL_DIRECTION_OFFSET.clone();
        }
    }
    
    public static class OrganHeartPaper extends BasePaperOrgan {
        public OrganHeartPaper() {
            super(MrqxItems.HEART_PAPER, MrqxItems.HEART_PAPER_WRITTEN);
            this.addScore(CCOrganScores.HEALTH, 0.5);
            this.writableOrganScore.add(CCOrganScores.HEALTH);
            this.writableOrganScore.add(CCOrganScores.EASE_OF_ACCESS);
            this.writableOrganScore.add(JsOrganScores.EXTREME_FITNESS);
            this.writeDirectionOffset = new int[][]{Directions.UP_DIRECTION_OFFSET.clone(), Directions.DOWN_DIRECTION_OFFSET.clone()};
        }
    }
    
    public static class OrganIntestinePaper extends BasePaperOrgan {
        public OrganIntestinePaper() {
            super(MrqxItems.INTESTINE_PAPER, MrqxItems.INTESTINE_PAPER_WRITTEN);
            this.addScore(CCOrganScores.NUTRITION, 0.5);
            this.writableOrganScore.add(CCOrganScores.NUTRITION);
            this.writableOrganScore.add(CCOrganScores.KNOCKBACK_RESISTANT);
            this.writeDirectionOffset = new int[][]{Directions.UP_LEFT_DIRECTION_OFFSET.clone(), Directions.DOWN_LEFT_DIRECTION_OFFSET.clone()};
        }
    }
    
    public static class OrganKidneyPaper extends BasePaperOrgan {
        public OrganKidneyPaper() {
            super(MrqxItems.KIDNEY_PAPER, MrqxItems.KIDNEY_PAPER_WRITTEN);
            this.addScore(CCOrganScores.FILTRATION, 0.5);
            this.writableOrganScore.add(CCOrganScores.FILTRATION);
            this.writableOrganScore.add(CCOrganScores.CLIMBING);
            this.writeDirectionOffset = new int[][]{Directions.RIGHT_DIRECTION_OFFSET.clone()};
        }
    }
    
    public static class OrganLiverPaper extends BasePaperOrgan {
        public OrganLiverPaper() {
            super(MrqxItems.LIVER_PAPER, MrqxItems.LIVER_PAPER_WRITTEN);
            this.addScore(CCOrganScores.DETOXIFICATION, 0.5);
            this.writableOrganScore.add(CCOrganScores.DETOXIFICATION);
            this.writableOrganScore.add(JsOrganScores.EXTREME_STRENGTH);
            this.writeDirectionOffset = new int[][]{Directions.RIGHT_DIRECTION_OFFSET.clone()};
        }
    }
    
    public static class OrganLungPaper extends BasePaperOrgan {
        public OrganLungPaper() {
            super(MrqxItems.LUNG_PAPER, MrqxItems.LUNG_PAPER_WRITTEN);
            this.addScore(CCOrganScores.BREATH_RECOVERY, 0.5)
                .addScore(CCOrganScores.BREATH_CAPACITY, 0.5)
                .addScore(CCOrganScores.ENDURANCE, 0.5);
            this.writableOrganScore.add(CCOrganScores.BREATH_RECOVERY);
            this.writableOrganScore.add(CCOrganScores.BREATH_CAPACITY);
            this.writableOrganScore.add(CCOrganScores.WATERBREATH);
            this.writeDirectionOffset = new int[][]{Directions.UP_DIRECTION_OFFSET.clone()};
        }
    }
    
    public static class OrganMusclePaper extends BasePaperOrgan {
        public OrganMusclePaper() {
            super(MrqxItems.MUSCLE_PAPER, MrqxItems.MUSCLE_PAPER_WRITTEN);
            this.addScore(CCOrganScores.STRENGTH, 0.5)
                .addScore(CCOrganScores.SPEED, 0.5);
            this.writableOrganScore.add(CCOrganScores.STRENGTH);
            this.writableOrganScore.add(CCOrganScores.SPEED);
            this.writableOrganScore.add(CCOrganScores.SWIM_SPEED);
            this.writeDirectionOffset = new int[][]{Directions.DOWN_RIGHT_DIRECTION_OFFSET.clone()};
        }
    }
    
    public static class OrganRibPaper extends BasePaperOrgan {
        public OrganRibPaper() {
            super(MrqxItems.RIB_PAPER, MrqxItems.RIB_PAPER_WRITTEN);
            this.addScore(CCOrganScores.DEFENSE, 0.5);
            this.writableOrganScore.add(CCOrganScores.DEFENSE);
            this.writableOrganScore.add(CCOrganScores.IMPACT_RESISTANT);
            this.writableOrganScore.add(JsOrganScores.KNOCKBACK);
            this.writeDirectionOffset = new int[][]{Directions.DOWN_LEFT_DIRECTION_OFFSET.clone()};
        }
    }
    
    public static class OrganSpinePaper extends BasePaperOrgan {
        public OrganSpinePaper() {
            super(MrqxItems.SPINE_PAPER, MrqxItems.SPINE_PAPER_WRITTEN);
            this.addScore(CCOrganScores.DEFENSE, 0.25)
                .addScore(CCOrganScores.NERVES, 0.5);
            this.writableOrganScore.add(CCOrganScores.NERVES);
            this.writableOrganScore.add(CCOrganScores.ENDURANCE);
            this.writableOrganScore.add(JsOrganScores.ATTACK_DODGE);
            this.writeDirectionOffset = new int[][]{Directions.UP_RIGHT_DIRECTION_OFFSET.clone()};
        }
    }
    
    public static class OrganSpleenPaper extends BasePaperOrgan {
        public OrganSpleenPaper() {
            super(MrqxItems.SPLEEN_PAPER, MrqxItems.SPLEEN_PAPER_WRITTEN);
            this.addScore(CCOrganScores.METABOLISM, 0.5);
            this.writableOrganScore.add(CCOrganScores.METABOLISM);
            this.writableOrganScore.add(JsOrganScores.CRIT_CHANCE);
            this.writeDirectionOffset = new int[][]{Directions.LEFT_DIRECTION_OFFSET.clone()};
        }
    }
    
    public static class OrganStomachPaper extends BasePaperOrgan {
        public OrganStomachPaper() {
            super(MrqxItems.STOMACH_PAPER, MrqxItems.STOMACH_PAPER_WRITTEN);
            this.addScore(CCOrganScores.DIGESTION, 0.5);
            this.writableOrganScore.add(CCOrganScores.DIGESTION);
            this.writableOrganScore.add(JsOrganScores.CRIT_DAMAGE);
            this.writeDirectionOffset = new int[][]{Directions.UP_LEFT_DIRECTION_OFFSET.clone()};
        }
    }
}
