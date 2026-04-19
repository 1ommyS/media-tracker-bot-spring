package com.indistudia.mediatrackerbotspring.bot.command;

import com.indistudia.mediatrackerbotspring.bot.CommandContext;

public interface Command {
    String execute(CommandContext context, String... args);
}
