package services;

import channels.InAppNotificationChannel;
import channels.PushNotificationChannel;
import dtos.NotificationDto;
import entities.UserPreference;
import entities.enums.ChannelType;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import repositories.UserPreferenceRepository;

import java.util.List;
import java.util.Set;

@ApplicationScoped
public class ChannelDispatcher {
    @Inject
    UserPreferenceRepository preferenceRepository;

    @Inject
    InAppNotificationChannel inAppNotificationChannel;

    @Inject
    PushNotificationChannel pushNotificationChannel;

    @Transactional
    public void dispatch(NotificationDto notification) {
        UserPreference preference =
                preferenceRepository.findById(notification.userId());

        if(preference == null) {
            preference = new UserPreference(
                    notification.userId(), Set.of(ChannelType.IN_APP));
            preferenceRepository.persist(preference);
        }

        for(ChannelType channelType : preference.getPreferredChannels()) {
            switch (channelType) {
                case PUSH -> pushNotificationChannel.send(notification);
                case IN_APP -> inAppNotificationChannel.send(notification);
            }
        }
    }

    public void dispatchBulk(List<NotificationDto> notifications){
        for(NotificationDto notification : notifications){
            dispatch(notification);
        }
    }
}
