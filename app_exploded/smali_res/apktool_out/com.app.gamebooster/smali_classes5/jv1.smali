.class public final Ljv1;
.super LQ01;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x3

    .line 1
    invoke-direct {p0, v0, v0, v1, v0}, LQ01;-><init>(LQ01;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;)V
    .locals 4

    const-string v0, "sku"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "iso"

    invoke-static {p2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "amount"

    invoke-static {p3, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljv1;-><init>()V

    const/16 v3, 0xc

    .line 3
    invoke-static {p0, v0, p1, v3}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    .line 4
    invoke-static {p0, v1, p2, v3}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    .line 5
    invoke-static {p0, v2, p3}, LQ01;->x(LQ01;Ljava/lang/String;Ljava/math/BigDecimal;)V

    return-void
.end method


# virtual methods
.method public final getAmount()Ljava/math/BigDecimal;
    .locals 1

    const-string v0, "amount"

    invoke-static {p0, v0}, LQ01;->e(LQ01;Ljava/lang/String;)Ljava/math/BigDecimal;

    move-result-object v0

    return-object v0
.end method

.method public final getIso()Ljava/lang/String;
    .locals 2

    const-string v0, "iso"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, LQ01;->s(Ljava/lang/String;Lte0;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final getSku()Ljava/lang/String;
    .locals 2

    const-string v0, "sku"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, LQ01;->s(Ljava/lang/String;Lte0;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
