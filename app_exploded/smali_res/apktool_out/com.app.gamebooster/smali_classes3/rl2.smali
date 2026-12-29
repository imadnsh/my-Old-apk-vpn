.class public abstract Lrl2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/time/Instant;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-string v0, "1970-01-01T00:00:00.000Z"

    invoke-static {v0}, Ljava/time/Instant;->parse(Ljava/lang/CharSequence;)Ljava/time/Instant;

    move-result-object v0

    const-string v1, "1582-10-15T00:00:00.000Z"

    invoke-static {v1}, Ljava/time/Instant;->parse(Ljava/lang/CharSequence;)Ljava/time/Instant;

    move-result-object v1

    sput-object v1, Lrl2;->a:Ljava/time/Instant;

    invoke-virtual {v0}, Ljava/time/Instant;->getEpochSecond()J

    invoke-virtual {v1}, Ljava/time/Instant;->getEpochSecond()J

    return-void
.end method
