.class public final Lui1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/compose/ui/input/pointer/PointerInputEventHandler;


# instance fields
.field public final synthetic a:Lte0;

.field public final synthetic b:LV31;

.field public final synthetic c:Lte0;


# direct methods
.method public constructor <init>(Lte0;LV31;Lte0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lui1;->a:Lte0;

    iput-object p2, p0, Lui1;->b:LV31;

    iput-object p3, p0, Lui1;->c:Lte0;

    return-void
.end method


# virtual methods
.method public final invoke(LYp1;LyF;)Ljava/lang/Object;
    .locals 6

    new-instance v1, Lki1;

    const/4 v0, 0x1

    iget-object v2, p0, Lui1;->a:Lte0;

    iget-object v3, p0, Lui1;->b:LV31;

    invoke-direct {v1, v2, v3, v0}, Lki1;-><init>(Lte0;LV31;I)V

    new-instance v2, LJg0;

    const/4 v0, 0x0

    const/4 v4, 0x2

    invoke-direct {v2, v3, v0, v4}, LJg0;-><init>(Ljava/lang/Object;LyF;I)V

    new-instance v3, LZV;

    const/4 v0, 0x3

    iget-object v4, p0, Lui1;->c:Lte0;

    invoke-direct {v3, v4, v0}, LZV;-><init>(Lte0;I)V

    const/4 v5, 0x1

    move-object v0, p1

    move-object v4, p2

    invoke-static/range {v0 .. v5}, Lc62;->d(LYp1;Lkotlin/jvm/functions/Function1;LHe0;Lkotlin/jvm/functions/Function1;LyF;I)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
