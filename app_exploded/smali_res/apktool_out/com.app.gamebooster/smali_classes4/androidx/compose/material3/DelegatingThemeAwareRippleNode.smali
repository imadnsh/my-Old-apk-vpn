.class final Landroidx/compose/material3/DelegatingThemeAwareRippleNode;
.super LLQ;
.source "SourceFile"

# interfaces
.implements LNC;
.implements Lnd1;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "Landroidx/compose/material3/DelegatingThemeAwareRippleNode;",
        "LLQ;",
        "LNC;",
        "Lnd1;",
        "LHz;",
        "color",
        "LHz;",
        "material3_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final c:LSx0;

.field private final color:LHz;

.field public final d:Z

.field public final e:F

.field public f:LEa;


# direct methods
.method public constructor <init>(LSx0;ZFLHz;)V
    .locals 0

    invoke-direct {p0}, LLQ;-><init>()V

    iput-object p1, p0, Landroidx/compose/material3/DelegatingThemeAwareRippleNode;->c:LSx0;

    iput-boolean p2, p0, Landroidx/compose/material3/DelegatingThemeAwareRippleNode;->d:Z

    iput p3, p0, Landroidx/compose/material3/DelegatingThemeAwareRippleNode;->e:F

    iput-object p4, p0, Landroidx/compose/material3/DelegatingThemeAwareRippleNode;->color:LHz;

    return-void
.end method

.method public static final synthetic u0(Landroidx/compose/material3/DelegatingThemeAwareRippleNode;)LHz;
    .locals 0

    iget-object p0, p0, Landroidx/compose/material3/DelegatingThemeAwareRippleNode;->color:LHz;

    return-object p0
.end method


# virtual methods
.method public final E()V
    .locals 2

    new-instance v0, Landroidx/compose/material3/b;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, Landroidx/compose/material3/b;-><init>(Landroidx/compose/material3/DelegatingThemeAwareRippleNode;I)V

    invoke-static {p0, v0}, Lpe0;->I(Lg11;Lte0;)V

    return-void
.end method

.method public final onAttach()V
    .locals 2

    new-instance v0, Landroidx/compose/material3/b;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, Landroidx/compose/material3/b;-><init>(Landroidx/compose/material3/DelegatingThemeAwareRippleNode;I)V

    invoke-static {p0, v0}, Lpe0;->I(Lg11;Lte0;)V

    return-void
.end method
