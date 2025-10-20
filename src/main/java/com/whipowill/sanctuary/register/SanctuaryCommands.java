package com.whipowill.sanctuary.register;

import net.fabricmc.fabric.api.command.v1.CommandRegistrationCallback;
import com.whipowill.sanctuary.command.SummonMobClass3Command;
import com.whipowill.sanctuary.command.SummonMobClass1Command;
import com.whipowill.sanctuary.command.SummonMobClass2Command;
import com.whipowill.sanctuary.command.SanctuaryInspectCommand;

public class SanctuaryCommands {

    public static void init(){
        CommandRegistrationCallback.EVENT.register(SummonMobClass1Command::register);
        CommandRegistrationCallback.EVENT.register(SummonMobClass2Command::register);
        CommandRegistrationCallback.EVENT.register(SummonMobClass3Command::register);
        CommandRegistrationCallback.EVENT.register((dispatcher, dedicated) -> SanctuaryInspectCommand.register(dispatcher));
    }


}
