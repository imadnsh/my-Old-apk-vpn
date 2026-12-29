.class public final synthetic LCq;
.super Lbf0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic b:LGq;

.field public final synthetic c:Lk91;

.field public final synthetic d:Lf3;


# direct methods
.method public constructor <init>(LGq;Lk91;Lf3;)V
    .locals 6

    iput-object p1, p0, LCq;->b:LGq;

    iput-object p2, p0, LCq;->c:Lk91;

    iput-object p3, p0, LCq;->d:Lf3;

    const-string v4, "bringIntoView$localRect(Landroidx/compose/foundation/relocation/BringIntoViewResponderNode;Landroidx/compose/ui/layout/LayoutCoordinates;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/geometry/Rect;"

    const/4 v5, 0x0

    const/4 v1, 0x0

    const-class v2, Laz0;

    const-string v3, "localRect"

    move-object v0, p0

    invoke-direct/range {v0 .. v5}, Lbf0;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, LCq;->c:Lk91;

    iget-object v1, p0, LCq;->d:Lf3;

    iget-object v2, p0, LCq;->b:LGq;

    invoke-static {v2, v0, v1}, LGq;->r0(LGq;Lk91;Lf3;)LiE1;

    move-result-object v0

    return-object v0
.end method
