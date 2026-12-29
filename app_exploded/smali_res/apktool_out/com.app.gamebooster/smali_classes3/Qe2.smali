.class public final LQe2;
.super LQ01;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x3

    invoke-direct {p0, v0, v0, v1, v0}, LQ01;-><init>(LQ01;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method


# virtual methods
.method public final getKey()Ljava/lang/String;
    .locals 2

    const-string v0, "key"

    sget-object v1, LQe2$a;->i:LQe2$a;

    invoke-virtual {p0, v0, v1}, LQ01;->s(Ljava/lang/String;Lte0;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 2

    const-string v0, "value"

    sget-object v1, LQe2$b;->i:LQe2$b;

    invoke-virtual {p0, v0, v1}, LQ01;->c(Ljava/lang/String;Lte0;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
