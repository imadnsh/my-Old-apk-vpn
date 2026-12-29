.class public final synthetic LLa;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lwd1;

.field public final synthetic b:Z

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(Lwd1;ZZ)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LLa;->a:Lwd1;

    iput-boolean p2, p0, LLa;->b:Z

    iput-boolean p3, p0, LLa;->c:Z

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    check-cast p1, LYP1;

    iget-object v0, p0, LLa;->a:Lwd1;

    invoke-interface {v0}, Lwd1;->a()J

    move-result-wide v3

    sget-object v0, LCP1;->c:LXP1;

    new-instance v1, LBP1;

    iget-boolean v2, p0, LLa;->b:Z

    if-eqz v2, :cond_0

    sget-object v2, Lij0;->b:Lij0;

    goto :goto_0

    :cond_0
    sget-object v2, Lij0;->c:Lij0;

    :goto_0
    iget-boolean v5, p0, LLa;->c:Z

    if-eqz v5, :cond_1

    sget-object v5, LAP1;->a:LAP1;

    goto :goto_1

    :cond_1
    sget-object v5, LAP1;->c:LAP1;

    :goto_1
    const-wide v6, 0x7fffffff7fffffffL

    and-long/2addr v6, v3

    const-wide v8, 0x7fc000007fc00000L    # 2.247117487993712E307

    cmp-long v6, v6, v8

    if-eqz v6, :cond_2

    const/4 v6, 0x1

    goto :goto_2

    :cond_2
    const/4 v6, 0x0

    :goto_2
    invoke-direct/range {v1 .. v6}, LBP1;-><init>(Lij0;JLAP1;Z)V

    invoke-interface {p1, v0, v1}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
