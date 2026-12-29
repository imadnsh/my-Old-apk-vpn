.class public final LLL;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:LHK0;

.field public final synthetic k:LSG;


# direct methods
.method public synthetic constructor <init>(LHK0;LSG;I)V
    .locals 0

    iput p3, p0, LLL;->i:I

    iput-object p1, p0, LLL;->j:LHK0;

    iput-object p2, p0, LLL;->k:LSG;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    iget v0, p0, LLL;->i:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LLL;->j:LHK0;

    invoke-virtual {v0}, LHK0;->c()Z

    move-result v1

    if-nez v1, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    new-instance v1, LML;

    const/4 v2, 0x0

    invoke-direct {v1, v0, v2}, LML;-><init>(LHK0;LyF;)V

    const/4 v0, 0x3

    iget-object v3, p0, LLL;->k:LSG;

    invoke-static {v3, v2, v2, v1, v0}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    const/4 v0, 0x1

    :goto_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LLL;->j:LHK0;

    invoke-virtual {v0}, LHK0;->d()Z

    move-result v1

    if-nez v1, :cond_1

    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    new-instance v1, LKL;

    const/4 v2, 0x0

    invoke-direct {v1, v0, v2}, LKL;-><init>(LHK0;LyF;)V

    const/4 v0, 0x3

    iget-object v3, p0, LLL;->k:LSG;

    invoke-static {v3, v2, v2, v1, v0}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    const/4 v0, 0x1

    :goto_1
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
