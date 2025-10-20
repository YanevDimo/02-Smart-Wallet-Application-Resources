package app.web.dto;


import jakarta.validation.constraints.NotNull;
import lombok.*;
import app.subscription.model.SubscriptionPeriod;

import java.util.UUID;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UpgradeRequest {

    @NotNull
    private SubscriptionPeriod period;

    @NotNull
    private UUID walletId;
}
