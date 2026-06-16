package net.mrqx.nfwc.mrqxextrapack.client.event;

import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraftforge.event.level.ChunkEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.mrqx.nfwc.mrqxextrapack.client.ClientHandler;

public class ChunkEventHandler {
    @SubscribeEvent
    public static void onChunkUnload(ChunkEvent.Unload event) {
        if (event.getLevel().isClientSide()) {
            ChunkAccess chunk = event.getChunk();
            ClientHandler.NETHERSEA_BRAND_MODELS.values().forEach(model ->
                model.clearCacheForChunk(chunk.getPos().x, chunk.getPos().z));
        }
    }
}
