.class public final LpP;
.super LXk1;
.source "SourceFile"


# static fields
.field public static final J:LPH1;


# instance fields
.field public final I:LOl1;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LIG;

    const/4 v1, 0x2

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LIG;-><init>(IB)V

    new-instance v1, LEb;

    const/16 v2, 0x11

    invoke-direct {v1, v2}, LEb;-><init>(I)V

    invoke-static {v0, v1}, Lth0;->H(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)LPH1;

    move-result-object v0

    sput-object v0, LpP;->J:LPH1;

    return-void
.end method

.method public constructor <init>(IFLte0;)V
    .locals 0

    invoke-direct {p0, p1, p2}, LXk1;-><init>(IF)V

    invoke-static {p3}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    iput-object p1, p0, LpP;->I:LOl1;

    return-void
.end method


# virtual methods
.method public final m()I
    .locals 1

    iget-object v0, p0, LpP;->I:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    return v0
.end method
