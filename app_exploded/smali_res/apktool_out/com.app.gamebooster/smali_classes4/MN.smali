.class public final LMN;
.super Lg11;
.source "SourceFile"

# interfaces
.implements LHW;


# instance fields
.field public final a:LSx0;

.field public b:Z

.field public c:Z

.field public d:Z


# direct methods
.method public constructor <init>(LSx0;)V
    .locals 0

    invoke-direct {p0}, Lg11;-><init>()V

    iput-object p1, p0, LMN;->a:LSx0;

    return-void
.end method


# virtual methods
.method public final draw(LKE;)V
    .locals 6

    move-object v0, p1

    check-cast v0, LwJ0;

    invoke-virtual {v0}, LwJ0;->a()V

    iget-object p1, v0, LwJ0;->a:Lvu;

    iget-boolean v1, p0, LMN;->b:Z

    if-eqz v1, :cond_0

    sget-wide v1, Lzz;->b:J

    const v3, 0x3e99999a    # 0.3f

    invoke-static {v3, v1, v2}, Lzz;->b(FJ)J

    move-result-wide v1

    invoke-interface {p1}, LIW;->b()J

    move-result-wide v3

    const/16 v5, 0x7a

    invoke-static/range {v0 .. v5}, LIW;->l(LIW;JJI)V

    return-void

    :cond_0
    iget-boolean v1, p0, LMN;->c:Z

    if-nez v1, :cond_2

    iget-boolean v1, p0, LMN;->d:Z

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    return-void

    :cond_2
    :goto_0
    sget-wide v1, Lzz;->b:J

    const v3, 0x3dcccccd    # 0.1f

    invoke-static {v3, v1, v2}, Lzz;->b(FJ)J

    move-result-wide v1

    invoke-interface {p1}, LIW;->b()J

    move-result-wide v3

    const/16 v5, 0x7a

    invoke-static/range {v0 .. v5}, LIW;->l(LIW;JJI)V

    return-void
.end method

.method public final onAttach()V
    .locals 4

    invoke-virtual {p0}, Lg11;->getCoroutineScope()LSG;

    move-result-object v0

    new-instance v1, LLN;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LLN;-><init>(LMN;LyF;)V

    const/4 v3, 0x3

    invoke-static {v0, v2, v2, v1, v3}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void
.end method
