package net.mrqx.nfwc.mrqxextrapack.util;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.storage.ServerLevelData;
import net.minecraft.world.level.timers.TimerCallback;
import net.minecraft.world.level.timers.TimerCallbacks;
import net.minecraft.world.level.timers.TimerQueue;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;

public class Scheduler<T> {
    private final TimerQueue<T> queue = new TimerQueue<>(new TimerCallbacks<>());
    private long timer = 0;
    
    public Scheduler() {
    }
    
    public void onTick(T entity) {
        queue.tick(entity, timer);
        timer++;
    }
    
    public void schedule(String key, long time, TimerCallback<T> callback) {
        queue.schedule(key, this.timer + time, Scheduler.createCallback(callback));
    }
    
    public static void serverScheduleHelper(ServerLevelData serverLevelData, String key, long time, TimerCallback<MinecraftServer> callback) {
        serverLevelData.getScheduledEvents().schedule(key, time, Scheduler.createCallback(callback));
    }
    
    public static <T> DummyTimerCallback<T> createCallback(TimerCallback<T> callback) {
        return callback::handle;
    }
    
    @FunctionalInterface
    public interface DummyTimerCallback<T> extends TimerCallback<T> {
        @Override
        void handle(T obj, TimerQueue<T> manager, long gameTime);
    }
    
    public static class DummyTimerCallbackSerializer<T> extends TimerCallback.Serializer<T, DummyTimerCallback<T>> {
        public DummyTimerCallbackSerializer() {
            super(MrqxExtraPack.prefix("dummy_callback"), DummyTimerCallback.class);
        }
        
        @Override
        public void serialize(CompoundTag tag, DummyTimerCallback<T> callback) {
        }
        
        @Override
        public DummyTimerCallback<T> deserialize(CompoundTag tag) {
            return (obj, manager, gameTime) -> MrqxExtraPack.LOGGER.warn("A DummyTimerCallback has been deserialized!");
        }
    }
}
