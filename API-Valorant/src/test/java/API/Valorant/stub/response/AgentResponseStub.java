package API.Valorant.stub.response;

import API.Valorant.client.response.AbilityResponse;
import API.Valorant.client.response.AgentResponse;

import java.util.List;

public class AgentResponseStub {

    public static AgentResponse create() {
        return AgentResponse
                .builder()
                .uuid("e370fa57-4757-3604-3648-499e1f642d3f")
                .displayName("Gekko")
                .description("Gekko the Angeleno leads a tight-knit crew of calamitous creatures. His buddies bound forward, scattering enemies out of the way, with Gekko chasing them down to regroup and go again.")
                .abilities(
                        List.of(
                                AbilityResponse
                                        .builder()
                                        .displayName("Wingman")
                                        .description("EQUIP Wingman. FIRE to send Wingman forward seeking enemies. Wingman unleashes a concussive blast toward the first enemy he sees. ALT FIRE when targeting a Spike site or planted Spike to have Wingman defuse or plant the Spike. To plant, Gekko must have the Spike in his inventory. When Wingman expires he reverts into a dormant globule. INTERACT to reclaim the globule and gain another Wingman charge after a short cooldown.")
                                        .slot("Ability1")
                                        .build()))
                .build();
    }
}
