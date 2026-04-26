package com.indistudia.mediatrackerbotspring.bot.statemachine.flow.wizard;

import com.indistudia.mediatrackerbotspring.integration.dto.MediaDto;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class WizardSession {
    private WizardStep step = WizardStep.WAITING_TITLE;
    private List<MediaDto> candidates;
    private String searchQuery;
    private MediaDto selectedMedia;
}
