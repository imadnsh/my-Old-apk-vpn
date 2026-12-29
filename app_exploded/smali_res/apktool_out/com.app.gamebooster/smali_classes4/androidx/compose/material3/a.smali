.class public final Landroidx/compose/material3/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHz;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/DelegatingThemeAwareRippleNode;


# direct methods
.method public constructor <init>(Landroidx/compose/material3/DelegatingThemeAwareRippleNode;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/compose/material3/a;->a:Landroidx/compose/material3/DelegatingThemeAwareRippleNode;

    return-void
.end method


# virtual methods
.method public final a()J
    .locals 6

    iget-object v0, p0, Landroidx/compose/material3/a;->a:Landroidx/compose/material3/DelegatingThemeAwareRippleNode;

    invoke-static {v0}, Landroidx/compose/material3/DelegatingThemeAwareRippleNode;->u0(Landroidx/compose/material3/DelegatingThemeAwareRippleNode;)LHz;

    move-result-object v1

    invoke-interface {v1}, LHz;->a()J

    move-result-wide v1

    const-wide/16 v3, 0x10

    cmp-long v5, v1, v3

    if-eqz v5, :cond_0

    return-wide v1

    :cond_0
    sget-object v1, LjJ1;->b:LYC;

    invoke-static {v0, v1}, Lbz0;->B(LNC;Ldv1;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LeJ1;

    if-eqz v1, :cond_1

    iget-wide v1, v1, LeJ1;->a:J

    cmp-long v3, v1, v3

    if-eqz v3, :cond_1

    return-wide v1

    :cond_1
    sget-object v1, LIE;->a:LYC;

    invoke-static {v0, v1}, Lbz0;->B(LNC;Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lzz;

    iget-wide v0, v0, Lzz;->a:J

    return-wide v0
.end method
