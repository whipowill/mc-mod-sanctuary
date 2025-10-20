package com.whipowill.sanctuary.component.interfaces;

import dev.onyxstudios.cca.api.v3.component.Component;
import dev.onyxstudios.cca.api.v3.component.tick.ServerTickingComponent;
import com.whipowill.sanctuary.ability.Ability;
import com.whipowill.sanctuary.rank.MobRank;
import net.minecraft.entity.boss.ServerBossBar;
import net.minecraft.entity.mob.MobEntity;

import java.util.List;

public interface ModifierComponent extends Component, ServerTickingComponent {

    void randomlySetRank();
    void randomlySetModifiers();
    List<Ability> getModifiers();
    void clearModifiers();
    void setTitle();
    MobRank getRank();
    void setRank(MobRank mobRank);
    void increaseHealth();
    ServerBossBar getBossBar();
}
