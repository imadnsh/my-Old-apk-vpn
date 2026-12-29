.class public final La82;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/compose/ui/input/pointer/PointerInputEventHandler;


# instance fields
.field public final synthetic a:LSG;

.field public final synthetic b:LV31;

.field public final synthetic c:Ls31;

.field public final synthetic d:LV31;


# direct methods
.method public constructor <init>(LSG;LV31;Ls31;LV31;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, La82;->a:LSG;

    iput-object p2, p0, La82;->b:LV31;

    iput-object p3, p0, La82;->c:Ls31;

    iput-object p4, p0, La82;->d:LV31;

    return-void
.end method


# virtual methods
.method public final invoke(LYp1;LyF;)Ljava/lang/Object;
    .locals 6

    new-instance v2, LZ72;

    iget-object v0, p0, La82;->c:Ls31;

    const/4 v1, 0x0

    iget-object v3, p0, La82;->a:LSG;

    iget-object v4, p0, La82;->b:LV31;

    invoke-direct {v2, v3, v4, v0, v1}, LZ72;-><init>(LSG;LV31;Ls31;LyF;)V

    new-instance v3, Lcb;

    const/4 v0, 0x7

    iget-object v1, p0, La82;->d:LV31;

    invoke-direct {v3, v1, v0}, Lcb;-><init>(LV31;I)V

    sget-object v0, Lc62;->a:LuW;

    new-instance v4, LDr1;

    invoke-direct {v4, p1}, LDr1;-><init>(LcR;)V

    new-instance v0, LL52;

    const/4 v5, 0x0

    move-object v1, p1

    invoke-direct/range {v0 .. v5}, LL52;-><init>(LYp1;LHe0;Lkotlin/jvm/functions/Function1;LDr1;LyF;)V

    invoke-static {v0, p2}, LZI;->m(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    sget-object v0, LTi2;->a:LTi2;

    if-ne p1, p2, :cond_0

    goto :goto_0

    :cond_0
    move-object p1, v0

    :goto_0
    if-ne p1, p2, :cond_1

    return-object p1

    :cond_1
    return-object v0
.end method
