.class public final Lzg2;
.super LAg2;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 2

    const-string v0, "UNKNOWN"

    const/4 v1, 0x2

    invoke-direct {p0, v0, v1}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method


# virtual methods
.method public final a(Llk2;)LAg2;
    .locals 1

    const-string v0, "nextType"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, LAg2;->b(Llk2;)LAg2;

    move-result-object p1

    sget-object v0, LAg2;->b:Lwg2;

    if-ne p1, v0, :cond_0

    return-object p0

    :cond_0
    return-object p1
.end method
