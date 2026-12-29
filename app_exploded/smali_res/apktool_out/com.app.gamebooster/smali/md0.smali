.class public final Lmd0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lld0;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:I

.field public final synthetic c:Landroidx/fragment/app/x;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/x;Ljava/lang/String;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lmd0;->c:Landroidx/fragment/app/x;

    iput-object p2, p0, Lmd0;->a:Ljava/lang/String;

    iput p3, p0, Lmd0;->b:I

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/ArrayList;Ljava/util/ArrayList;)Z
    .locals 6

    iget-object v0, p0, Lmd0;->c:Landroidx/fragment/app/x;

    iget-object v1, v0, Landroidx/fragment/app/x;->z:Landroidx/fragment/app/o;

    if-eqz v1, :cond_0

    iget v2, p0, Lmd0;->b:I

    if-gez v2, :cond_0

    iget-object v2, p0, Lmd0;->a:Ljava/lang/String;

    if-nez v2, :cond_0

    invoke-virtual {v1}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/x;

    move-result-object v1

    const/4 v2, -0x1

    const/4 v3, 0x0

    invoke-virtual {v1, v2, v3}, Landroidx/fragment/app/x;->U(II)Z

    move-result v1

    if-eqz v1, :cond_0

    return v3

    :cond_0
    iget v4, p0, Lmd0;->b:I

    const/4 v5, 0x1

    iget-object v3, p0, Lmd0;->a:Ljava/lang/String;

    move-object v1, p1

    move-object v2, p2

    invoke-virtual/range {v0 .. v5}, Landroidx/fragment/app/x;->V(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;II)Z

    move-result p1

    return p1
.end method
