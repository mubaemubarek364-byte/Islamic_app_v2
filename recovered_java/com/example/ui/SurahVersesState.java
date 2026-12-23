/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.example.ui;

import androidx.compose.runtime.internal.StabilityInferred;
import com.example.data.QuranVerse;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 2, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t\u00a8\u0006\n\u00c0\u0006\u0003"}, d2={"Lcom/example/ui/SurahVersesState;", "", "Idle", "Loading", "Success", "Error", "Lcom/example/ui/SurahVersesState$Error;", "Lcom/example/ui/SurahVersesState$Idle;", "Lcom/example/ui/SurahVersesState$Loading;", "Lcom/example/ui/SurahVersesState$Success;", "app"})
public interface SurahVersesState {

    @Metadata(mv={2, 2, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0003J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001J\t\u0010\u0010\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0011"}, d2={"Lcom/example/ui/SurahVersesState$Error;", "Lcom/example/ui/SurahVersesState;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app"})
    @StabilityInferred(parameters=1)
    public static final class Error
    implements SurahVersesState {
        @NotNull
        private final String message;
        public static final int $stable;

        public Error(@NotNull String message) {
            Intrinsics.checkNotNullParameter((Object)message, (String)"message");
            this.message = message;
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final String component1() {
            return this.message;
        }

        @NotNull
        public final Error copy(@NotNull String message) {
            Intrinsics.checkNotNullParameter((Object)message, (String)"message");
            return new Error(message);
        }

        public static /* synthetic */ Error copy$default(Error error, String string, int n, Object object) {
            if ((n & 1) != 0) {
                string = error.message;
            }
            return error.copy(string);
        }

        @NotNull
        public String toString() {
            return "Error(message=" + this.message + ")";
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error)other;
            return Intrinsics.areEqual((Object)this.message, (Object)error.message);
        }
    }

    @Metadata(mv={2, 2, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2={"Lcom/example/ui/SurahVersesState$Idle;", "Lcom/example/ui/SurahVersesState;", "<init>", "()V", "app"})
    @StabilityInferred(parameters=1)
    public static final class Idle
    implements SurahVersesState {
        @NotNull
        public static final Idle INSTANCE = new Idle();
        public static final int $stable;

        private Idle() {
        }
    }

    @Metadata(mv={2, 2, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2={"Lcom/example/ui/SurahVersesState$Loading;", "Lcom/example/ui/SurahVersesState;", "<init>", "()V", "app"})
    @StabilityInferred(parameters=1)
    public static final class Loading
    implements SurahVersesState {
        @NotNull
        public static final Loading INSTANCE = new Loading();
        public static final int $stable;

        private Loading() {
        }
    }

    @Metadata(mv={2, 2, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\u0013"}, d2={"Lcom/example/ui/SurahVersesState$Success;", "Lcom/example/ui/SurahVersesState;", "verses", "", "Lcom/example/data/QuranVerse;", "<init>", "(Ljava/util/List;)V", "getVerses", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app"})
    @StabilityInferred(parameters=0)
    public static final class Success
    implements SurahVersesState {
        @NotNull
        private final List<QuranVerse> verses;
        public static final int $stable = 8;

        public Success(@NotNull List<QuranVerse> verses) {
            Intrinsics.checkNotNullParameter(verses, (String)"verses");
            this.verses = verses;
        }

        @NotNull
        public final List<QuranVerse> getVerses() {
            return this.verses;
        }

        @NotNull
        public final List<QuranVerse> component1() {
            return this.verses;
        }

        @NotNull
        public final Success copy(@NotNull List<QuranVerse> verses) {
            Intrinsics.checkNotNullParameter(verses, (String)"verses");
            return new Success(verses);
        }

        public static /* synthetic */ Success copy$default(Success success, List list, int n, Object object) {
            if ((n & 1) != 0) {
                list = success.verses;
            }
            return success.copy(list);
        }

        @NotNull
        public String toString() {
            return "Success(verses=" + this.verses + ")";
        }

        public int hashCode() {
            return ((Object)this.verses).hashCode();
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success)other;
            return Intrinsics.areEqual(this.verses, success.verses);
        }
    }
}
