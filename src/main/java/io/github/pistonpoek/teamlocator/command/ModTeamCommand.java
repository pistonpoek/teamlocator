package io.github.pistonpoek.teamlocator.command;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import io.github.pistonpoek.teamlocator.util.ModIdentifier;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.TeamArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Team;

/**
 * Mod specific class that provides similar functionality to respective vanilla class.
 *
 * @see net.minecraft.server.commands.TeamCommand
 */
public class ModTeamCommand {
    public static final String TEAM_LOCATOR_BAR_VISIBILITY_SUCCESS_KEY =
            createTranslationKey("option.locatorBarVisibility.success");
    public static final String TEAM_LOCATOR_BAR_VISIBILITY_UNCHANGED_KEY =
            createTranslationKey("option.locatorBarVisibility.unchanged");

    private static final SimpleCommandExceptionType ERROR_TEAM_LOCATOR_BAR_VISIBILITY_UNCHANGED =
            new SimpleCommandExceptionType(Component.translatable(TEAM_LOCATOR_BAR_VISIBILITY_UNCHANGED_KEY));

    /**
     * Register the spell command.
     *
     * @param dispatcher     Dispatcher to register the command to.
     * @param registryAccess Entry point to access registries used by the command.
     * @param environment    Environment that the command is being registered for.
     * @see net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback
     */
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher,
                                CommandBuildContext registryAccess,
                                Commands.CommandSelection environment) {
        var teamCommand = dispatcher.getRoot().getChild("team");
        if (teamCommand == null) {
            return;
        }

        var modifyTeamCommand = teamCommand.getChild("modify").getChild("team");

        modifyTeamCommand.addChild(
                Commands.literal("locatorBarVisibility")
                        .then(Commands.literal("never")
                                .executes(setLocatorBarVisibilityCommand(Team.Visibility.NEVER))
                        )
                        .then(Commands.literal("hideForOtherTeams")
                                .executes(setLocatorBarVisibilityCommand(Team.Visibility.HIDE_FOR_OTHER_TEAMS))
                        )
                        .then(Commands.literal("hideForOwnTeam")
                                .executes(setLocatorBarVisibilityCommand(Team.Visibility.HIDE_FOR_OWN_TEAM))
                        )
                        .then(Commands.literal("always")
                                .executes(setLocatorBarVisibilityCommand(Team.Visibility.ALWAYS))
                        ).build()
        );
    }

    /**
     * Create a set locator bar visibility command.
     *
     * @param visibility Visibility value to set locator bar in the command action.
     * @return Command that sets the locator bar visibility to the specified value.
     */
    private static Command<CommandSourceStack> setLocatorBarVisibilityCommand(final Team.Visibility visibility) {
        return context ->
                setLocatorBarVisibility(context.getSource(), TeamArgument.getTeam(context, "team"), visibility);
    }

    /**
     * Set locator bar visibility from a command source.
     *
     * @param source Command source stack to set locator bar visibility from.
     * @param team Player team to set locator bar visibility on.
     * @param visibility Visibility value to set for the specified team.
     * @return Command result returned by setting the locator bar visibility.
     * @throws CommandSyntaxException Command syntax exception thrown when command is incorrectly used.
     */
    private static int setLocatorBarVisibility(
            final CommandSourceStack source,
            final PlayerTeam team,
            final Team.Visibility visibility) throws CommandSyntaxException {

        if (team.teamlocator$getLocatorBarVisibility() == visibility) {
            throw ERROR_TEAM_LOCATOR_BAR_VISIBILITY_UNCHANGED.create();
        }

        team.teamlocator$setLocatorBarVisibility(visibility);
        source.sendSuccess(
                () -> Component.translatable(TEAM_LOCATOR_BAR_VISIBILITY_SUCCESS_KEY,
                        team.getFormattedDisplayName(), visibility.getDisplayName()), true
        );
        return 0;
    }

    /**
     * Create a spell commands translation key for the specified path.
     *
     * @param path String path to create the translation key with.
     * @return String translation key based on the specified path for the spell command.
     */
    private static String createTranslationKey(String path) {
        return ModIdentifier.createTranslationKey("commands", "team." + path);
    }
}
