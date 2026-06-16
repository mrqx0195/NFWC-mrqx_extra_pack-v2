package net.mrqx.nfwc.mrqxextrapack.registry;

import net.mrqx.nfwc.mrqxextrapack.organ.BaseOrgan;
import net.mrqx.nfwc.mrqxextrapack.organ.OrganMrqx0195;
import net.mrqx.nfwc.mrqxextrapack.organ.OrganRegistry;
import net.mrqx.nfwc.mrqxextrapack.organ.food.OrganCompressedBiscuit;
import net.mrqx.nfwc.mrqxextrapack.organ.food.OrganGoldenCompressedBiscuit;
import net.mrqx.nfwc.mrqxextrapack.organ.infected.OrganActivatedGiantTumor;
import net.mrqx.nfwc.mrqxextrapack.organ.infected.OrganMalignantTumor;
import net.mrqx.nfwc.mrqxextrapack.organ.other.OrganGoldenLibra;
import net.mrqx.nfwc.mrqxextrapack.organ.other.OrganMiniEndCrystal;
import net.mrqx.nfwc.mrqxextrapack.organ.paper.*;
import net.mrqx.nfwc.mrqxextrapack.organ.seaborn.BaseSeabornOrgan;
import net.mrqx.nfwc.mrqxextrapack.organ.sponsor.OrganProfoundMagicHeart;

import java.util.Collection;
import java.util.HashSet;

public final class MrqxOrgans {
    public static void registerOrgans() {
        OrganRegistry.get()
            // —————————— 纸器官 ——————————
            .registerAll(PAPERS)
            .registerAll(WRITTEN_PAPERS)
            .register(new OrganQuillPen())
            .register(new OrganEnchantedQuillPen())
            .register(new OrganArcaneQuillPen())
            .register(new OrganDivinePen())
            .register(new OrganDivinePenMagic())
            .register(new OrganDivinePenRose())
            .register(new OrganDivinePenGula())
            .register(new OrganDivinePenChaos())
            .register(new OrganPaperInk())
            // —————————— 深海器官 ——————————
            .register(new BaseSeabornOrgan(MrqxItems.APPENDIX_ASSIMILATION_MUTATION))
            .register(new BaseSeabornOrgan(MrqxItems.HEART_TIDAL_ELEGY))
            .register(new BaseSeabornOrgan(MrqxItems.INTESTINE_SURVIVAL_OF_THE_FITTEST))
            .register(new BaseSeabornOrgan(MrqxItems.KIDNEY_MOON_IN_THE_WATER))
            .register(new BaseSeabornOrgan(MrqxItems.LIVER_TIDE_OBSERVATION))
            .register(new BaseSeabornOrgan(MrqxItems.LUNG_THE_TIDE_SURGES_THE_TIDE_RECEDES))
            .register(new BaseSeabornOrgan(MrqxItems.MUSCLE_BONE_FRACTURE))
            .register(new BaseSeabornOrgan(MrqxItems.PANCREAS_GROUP_HUNTING))
            .register(new BaseSeabornOrgan(MrqxItems.RIB_THE_PRESSURE_TO_SURVIVE))
            .register(new BaseSeabornOrgan(MrqxItems.SPINE_ABYSSAL_INTUITION))
            .register(new BaseSeabornOrgan(MrqxItems.SPLEEN_ADHERING_TO_NATURE))
            .register(new BaseSeabornOrgan(MrqxItems.STOMACH_ABYSSAL_PREDATOR))
            // —————————— 食物器官 ——————————
            .register(new OrganCompressedBiscuit())
            .register(new OrganGoldenCompressedBiscuit())
            // —————————— 感染器官 ——————————
            .register(new OrganActivatedGiantTumor())
            .register(new OrganMalignantTumor())
            // —————————— 赞助者器官 ——————————
            .register(new OrganProfoundMagicHeart())
            // —————————— 其他散件器官 ——————————
            .register(new OrganMrqx0195())
            .register(new OrganGoldenLibra())
            .register(new OrganMiniEndCrystal())
        ;
    }
    
    public static final Collection<BaseOrgan> PAPERS = new HashSet<>();
    public static final Collection<BaseOrgan> WRITTEN_PAPERS = new HashSet<>();
    
    static {
        PAPERS.add(new BasePaperOrgan.OrganAppendixPaper());
        PAPERS.add(new BasePaperOrgan.OrganHeartPaper());
        PAPERS.add(new BasePaperOrgan.OrganIntestinePaper());
        PAPERS.add(new BasePaperOrgan.OrganKidneyPaper());
        PAPERS.add(new BasePaperOrgan.OrganLiverPaper());
        PAPERS.add(new BasePaperOrgan.OrganLungPaper());
        PAPERS.add(new BasePaperOrgan.OrganMusclePaper());
        PAPERS.add(new BasePaperOrgan.OrganRibPaper());
        PAPERS.add(new BasePaperOrgan.OrganSpinePaper());
        PAPERS.add(new BasePaperOrgan.OrganSpleenPaper());
        PAPERS.add(new BasePaperOrgan.OrganStomachPaper());
        WRITTEN_PAPERS.add(new BaseWrittenPaperOrgan.OrganAppendixPaperWritten());
        WRITTEN_PAPERS.add(new BaseWrittenPaperOrgan.OrganHeartPaperWritten());
        WRITTEN_PAPERS.add(new BaseWrittenPaperOrgan.OrganIntestinePaperWritten());
        WRITTEN_PAPERS.add(new BaseWrittenPaperOrgan.OrganKidneyPaperWritten());
        WRITTEN_PAPERS.add(new BaseWrittenPaperOrgan.OrganLiverPaperWritten());
        WRITTEN_PAPERS.add(new BaseWrittenPaperOrgan.OrganLungPaperWritten());
        WRITTEN_PAPERS.add(new BaseWrittenPaperOrgan.OrganMusclePaperWritten());
        WRITTEN_PAPERS.add(new BaseWrittenPaperOrgan.OrganRibPaperWritten());
        WRITTEN_PAPERS.add(new BaseWrittenPaperOrgan.OrganSpinePaperWritten());
        WRITTEN_PAPERS.add(new BaseWrittenPaperOrgan.OrganSpleenPaperWritten());
        WRITTEN_PAPERS.add(new BaseWrittenPaperOrgan.OrganStomachPaperWritten());
    }
}
