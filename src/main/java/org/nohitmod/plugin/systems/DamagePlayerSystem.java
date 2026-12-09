package org.nohitmod.plugin.systems;

import com.hypixel.hytale.component.*;
import com.hypixel.hytale.component.query.Query;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.modules.entity.damage.*;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import javax.annotation.Nonnull;

public class DamagePlayerSystem extends DamageEventSystem {

    @Override
    public void handle(
            int i,
            @NonNull ArchetypeChunk<EntityStore> archetypeChunk,
            @NonNull Store<EntityStore> store,
            @NonNull CommandBuffer<EntityStore> commandBuffer,
            @NonNull Damage damage) {

        if (damage.getAmount() == 0) return;

        Ref<EntityStore> ref = archetypeChunk.getReferenceTo(i);
        if (!ref.isValid()) return;

        DamageCause damageCause = DamageCause.getAssetMap().getAsset(damage.getDamageCauseIndex());
        if (damageCause == null) return;

        // Avoid infinite loops
        if (damageCause.getId().equalsIgnoreCase("Execution")) return;

        DamageSystems.executeDamage(ref, commandBuffer, new Damage(Damage.NULL_SOURCE, DamageCause.getAssetMap().getIndex("Execution"), 9999999));
    }

    /**
     * Returns to the {@link DamageModule} the inspected damage
     * Allows the Damage module to read when an entity successfully received an attack
     *
     * @return Returns the InspectDamageGroup
     *
     * Note: Without this, the damage event won't trigger
     */
    @Override
    @Nonnull
    public SystemGroup<EntityStore> getGroup() {
        return DamageModule.get().getInspectDamageGroup();
    }

    @Override
    public @Nullable Query<EntityStore> getQuery() {
        return Player.getComponentType();
    }
}
