.class public final Landroidx/compose/material3/b;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Landroidx/compose/material3/DelegatingThemeAwareRippleNode;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/DelegatingThemeAwareRippleNode;I)V
    .locals 0

    iput p2, p0, Landroidx/compose/material3/b;->i:I

    iput-object p1, p0, Landroidx/compose/material3/b;->j:Landroidx/compose/material3/DelegatingThemeAwareRippleNode;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 8

    iget v0, p0, Landroidx/compose/material3/b;->i:I

    iget-object v1, p0, Landroidx/compose/material3/b;->j:Landroidx/compose/material3/DelegatingThemeAwareRippleNode;

    packed-switch v0, :pswitch_data_0

    sget-object v0, LjJ1;->b:LYC;

    invoke-static {v1, v0}, Lbz0;->B(LNC;Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LeJ1;

    if-nez v0, :cond_0

    iget-object v0, v1, Landroidx/compose/material3/DelegatingThemeAwareRippleNode;->f:LEa;

    if-eqz v0, :cond_1

    invoke-virtual {v1, v0}, LLQ;->s0(LJQ;)V

    goto :goto_0

    :cond_0
    iget-object v0, v1, Landroidx/compose/material3/DelegatingThemeAwareRippleNode;->f:LEa;

    if-nez v0, :cond_1

    new-instance v6, Landroidx/compose/material3/a;

    invoke-direct {v6, v1}, Landroidx/compose/material3/a;-><init>(Landroidx/compose/material3/DelegatingThemeAwareRippleNode;)V

    new-instance v7, Landroidx/compose/material3/b;

    const/4 v0, 0x0

    invoke-direct {v7, v1, v0}, Landroidx/compose/material3/b;-><init>(Landroidx/compose/material3/DelegatingThemeAwareRippleNode;I)V

    iget-object v3, v1, Landroidx/compose/material3/DelegatingThemeAwareRippleNode;->c:LSx0;

    iget-boolean v4, v1, Landroidx/compose/material3/DelegatingThemeAwareRippleNode;->d:Z

    iget v5, v1, Landroidx/compose/material3/DelegatingThemeAwareRippleNode;->e:F

    sget-object v0, LkJ1;->a:Llf2;

    new-instance v2, LEa;

    invoke-direct/range {v2 .. v7}, Landroidx/compose/material/ripple/RippleNode;-><init>(LSx0;ZFLandroidx/compose/material3/a;Landroidx/compose/material3/b;)V

    invoke-virtual {v1, v2}, LLQ;->r0(LJQ;)V

    iput-object v2, v1, Landroidx/compose/material3/DelegatingThemeAwareRippleNode;->f:LEa;

    :cond_1
    :goto_0
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_0
    sget-object v0, LjJ1;->b:LYC;

    invoke-static {v1, v0}, Lbz0;->B(LNC;Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LeJ1;

    sget-object v0, Lpe0;->e:LcJ1;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
