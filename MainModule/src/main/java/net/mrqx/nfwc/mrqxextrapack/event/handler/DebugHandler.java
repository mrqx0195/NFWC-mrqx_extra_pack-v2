package net.mrqx.nfwc.mrqxextrapack.event.handler;

import dev.ftb.mods.ftbquests.item.FTBQuestsItems;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Items;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.loading.FMLLoader;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.util.QuestUtils;

import java.io.IOException;
import java.nio.file.Path;

@Mod.EventBusSubscriber
public final class DebugHandler {
    @SubscribeEvent
    public static void onInteract(PlayerInteractEvent.EntityInteract event) {
        if (!FMLLoader.isProduction() && event.getItemStack().is(Items.STICK) && event.getEntity() instanceof ServerPlayer serverPlayer) {
            if (serverPlayer.getOffhandItem().is(FTBQuestsItems.BOOK.get())) {
                MinecraftServer server = serverPlayer.getServer();
                if (server != null) {
                    Path serverPath = server.getServerDirectory().toPath();
                    Path newQuest = serverPath.resolve("config/ftbquests_original");
                    Path oldQuest = serverPath.resolve("config/ftbquests");
                    Path output = serverPath.resolve("mrqx_extra_pack_quests.json");
                    try {
                        QuestUtils.exportPatches(newQuest, oldQuest, output, String.valueOf(MrqxExtraPack.version), "Main FTBQuests of mrqx Extra Pack.");
                        MrqxExtraPack.LOGGER.info("Exported patches to JSON file.");
                    } catch (IOException e) {
                        MrqxExtraPack.LOGGER.warn("Error while exporting patches", e);
                    }
                }
                event.setCanceled(true);
            }
        }
    }
}
