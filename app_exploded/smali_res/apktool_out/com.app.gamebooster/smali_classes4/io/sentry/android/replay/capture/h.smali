.class public final Lio/sentry/android/replay/capture/h;
.super Lio/sentry/android/replay/capture/j;
.source "SourceFile"


# instance fields
.field public final a:Lio/sentry/W2;

.field public final b:Lio/sentry/C1;


# direct methods
.method public constructor <init>(Lio/sentry/W2;Lio/sentry/C1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/sentry/android/replay/capture/h;->a:Lio/sentry/W2;

    iput-object p2, p0, Lio/sentry/android/replay/capture/h;->b:Lio/sentry/C1;

    return-void
.end method

.method public static a(Lio/sentry/android/replay/capture/h;Lio/sentry/h0;)V
    .locals 2

    new-instance v0, Lio/sentry/L;

    invoke-direct {v0}, Lio/sentry/L;-><init>()V

    if-eqz p1, :cond_0

    iget-object v1, p0, Lio/sentry/android/replay/capture/h;->a:Lio/sentry/W2;

    iget-object p0, p0, Lio/sentry/android/replay/capture/h;->b:Lio/sentry/C1;

    iput-object p0, v0, Lio/sentry/L;->h:Lio/sentry/C1;

    invoke-interface {p1, v1, v0}, Lio/sentry/h0;->t(Lio/sentry/W2;Lio/sentry/L;)Lio/sentry/protocol/w;

    return-void

    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lio/sentry/android/replay/capture/h;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lio/sentry/android/replay/capture/h;

    iget-object v1, p0, Lio/sentry/android/replay/capture/h;->a:Lio/sentry/W2;

    iget-object v3, p1, Lio/sentry/android/replay/capture/h;->a:Lio/sentry/W2;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lio/sentry/android/replay/capture/h;->b:Lio/sentry/C1;

    iget-object p1, p1, Lio/sentry/android/replay/capture/h;->b:Lio/sentry/C1;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    return v2

    :cond_3
    return v0
.end method

.method public final hashCode()I
    .locals 2

    iget-object v0, p0, Lio/sentry/android/replay/capture/h;->a:Lio/sentry/W2;

    invoke-virtual {v0}, Lio/sentry/W2;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lio/sentry/android/replay/capture/h;->b:Lio/sentry/C1;

    invoke-virtual {v1}, Lio/sentry/C1;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Created(replay="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lio/sentry/android/replay/capture/h;->a:Lio/sentry/W2;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", recording="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lio/sentry/android/replay/capture/h;->b:Lio/sentry/C1;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
