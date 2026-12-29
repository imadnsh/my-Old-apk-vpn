.class public abstract LxJ0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LdR;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    invoke-static {}, LGa2;->b()LdR;

    move-result-object v0

    sput-object v0, LxJ0;->a:LdR;

    return-void
.end method

.method public static final a(Landroidx/compose/ui/node/LayoutNode;)LJj1;
    .locals 0

    iget-object p0, p0, Landroidx/compose/ui/node/LayoutNode;->o:LJj1;

    if-eqz p0, :cond_0

    return-object p0

    :cond_0
    const-string p0, "LayoutNode should be attached to an owner"

    invoke-static {p0}, LLz;->q(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    move-result-object p0

    throw p0
.end method
