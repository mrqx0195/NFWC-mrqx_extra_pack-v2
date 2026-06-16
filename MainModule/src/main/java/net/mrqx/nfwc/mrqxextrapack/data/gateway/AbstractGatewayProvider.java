package net.mrqx.nfwc.mrqxextrapack.data.gateway;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.serialization.JsonOps;
import dev.shadowsoffire.gateways.gate.*;
import dev.shadowsoffire.gateways.gate.endless.ApplicationMode;
import dev.shadowsoffire.gateways.gate.endless.EndlessGateway;
import dev.shadowsoffire.gateways.gate.normal.NormalGateway;
import dev.shadowsoffire.placebo.json.RandomAttributeModifier;
import dev.shadowsoffire.placebo.util.StepFunction;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@SuppressWarnings({"unused", "SameParameterValue"})
public abstract class AbstractGatewayProvider implements DataProvider {
    protected final PackOutput.PathProvider pathProvider;
    private final String namespace;
    private final Map<String, JsonElement> gateways = new LinkedHashMap<>();
    
    public AbstractGatewayProvider(PackOutput output, String namespace) {
        this.pathProvider = output.createPathProvider(PackOutput.Target.DATA_PACK, "gateways");
        this.namespace = namespace;
    }
    
    protected void registerGateway(String fileName, NormalGateway gateway) {
        JsonElement json = NormalGateway.CODEC
            .encodeStart(JsonOps.INSTANCE, gateway)
            .getOrThrow(false, msg -> {
                throw new RuntimeException("Cannot encode Gateway [" + fileName + "]: " + msg);
            });
        this.gateways.put(fileName, json);
    }
    
    protected void registerGateway(String fileName, EndlessGateway gateway) {
        JsonElement json = EndlessGateway.CODEC
            .encodeStart(JsonOps.INSTANCE, gateway)
            .getOrThrow(false, msg -> {
                throw new RuntimeException("Cannot encode Gateway [" + fileName + "]: " + msg);
            });
        if (json instanceof JsonObject jsonObject) {
            jsonObject.addProperty("type", "gateways:endless");
        }
        this.gateways.put(fileName, json);
    }
    
    @Override
    public CompletableFuture<?> run(CachedOutput output) {
        GatewayRegistry.INSTANCE.registerToBus();
        WaveModifier.initSerializers();
        Reward.initSerializers();
        WaveEntity.initSerializers();
        Failure.initSerializers();
        ApplicationMode.initSerializers();
        this.generate();
        CompletableFuture<?>[] futures = this.gateways.entrySet().stream()
            .map(entry -> {
                ResourceLocation loc = ResourceLocation.fromNamespaceAndPath(namespace, entry.getKey());
                return DataProvider.saveStable(output, entry.getValue(), this.pathProvider.json(loc));
            })
            .toArray(CompletableFuture[]::new);
        return CompletableFuture.allOf(futures);
    }
    
    public abstract void generate();
    
    public static WaveModifier.AttributeModifier attributeModifier(Attribute attribute, AttributeModifier.Operation op, StepFunction value) {
        return new WaveModifier.AttributeModifier(new RandomAttributeModifier(attribute, op, value));
    }
}
