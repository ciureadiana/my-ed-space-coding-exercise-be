package co.my.ed.space.application.dto;

import co.my.ed.space.application.query.access.AccessDenialReason;

public record AccessResult(
        boolean allowed,
        AccessDenialReason reason
) {
    public static AccessResult success() {
        return new AccessResult(true, null);
    }

    public static AccessResult failure(AccessDenialReason reason) {
        return new AccessResult(false, reason);
    }
}