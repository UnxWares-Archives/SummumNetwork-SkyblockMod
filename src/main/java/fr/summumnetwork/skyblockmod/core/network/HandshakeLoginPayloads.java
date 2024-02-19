package fr.summumnetwork.skyblockmod.core.network;

import fr.summumnetwork.skyblockmod.common.enums.PlayerSyncState;
import net.minecraft.network.PacketBuffer;

import java.util.function.IntSupplier;

public class HandshakeLoginPayloads {

    static class Indexed implements IntSupplier {
        private int loginIndex;

        public void setLoginIndex(int loginIndex) {
            this.loginIndex = loginIndex;
        }

        public int getLoginIndex() {
            return loginIndex;
        }

        @Override
        public int getAsInt() {
            return getLoginIndex();
        }
    }

    public static class CAcknowledgeLoginPayload extends Indexed {

        private final AcknowledgeType type;

        public CAcknowledgeLoginPayload(AcknowledgeType type) {
            this.type = type;
        }

        static CAcknowledgeLoginPayload decode(PacketBuffer input) {
            final AcknowledgeType type = AcknowledgeType.getById(input.readInt());
            return new CAcknowledgeLoginPayload(type);
        }

        public void encode(PacketBuffer output) {
            output.writeInt(this.type.getId());
        }

        public AcknowledgeType getType() {
            return type;
        }

        public enum AcknowledgeType {
            NOTHING(0),
            PLAYER_SYNC_RETRIEVE(1),
            PLAYER_SYNC_UPDATE(2),
            PLAYER_SYNC_PRIVILEGES(3),
            PLAYER_SYNC_SKYBLOCK_PROFILE(4);

            private final int id;

            AcknowledgeType(int id) {
                this.id = id;
            }

            public int getId() {
                return id;
            }

            static AcknowledgeType getById(int id) {
                for (AcknowledgeType type : values()) {
                    if (type.getId() == id) return type;
                }
                return null;
            }
        }
    }

    public static class SPlayerSyncLoginPayload extends Indexed {

        private final PlayerSyncState step;

        public SPlayerSyncLoginPayload(PlayerSyncState step) {
            this.step = step;
        }

        public static SPlayerSyncLoginPayload decode(PacketBuffer input) {
            final PlayerSyncState step = PlayerSyncState.getById(input.readInt());

            return new SPlayerSyncLoginPayload(step);
        }

        public void encode(PacketBuffer output) {
            output.writeInt(this.step.getId());
        }

        public PlayerSyncState getStep() {
            return this.step;
        }
    }
}
