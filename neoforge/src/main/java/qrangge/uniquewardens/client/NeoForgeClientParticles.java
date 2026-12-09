package qrangge.uniquewardens.client;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.registries.DeferredClientRegister;
import qrangge.uniquewardens.Constants;
import qrangge.uniquewardens.UniqueWardens;
import qrangge.uniquewardens.client.particle.RitualFlameParticle;

public final class NeoForgeClientParticles {
    private static final DeferredClientRegister.ParticleProviders PROVIDERS =
            new DeferredClientRegister.ParticleProviders(Constants.MOD_ID);

    static {
        PROVIDERS.registerSpriteRegistration(UniqueWardens.RITUAL_FLAME, () -> RitualFlameParticle.Provider::new);
    }

    public static void register(IEventBus bus) { PROVIDERS.register(bus); }
}