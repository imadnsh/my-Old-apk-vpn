.class public final Le71;
.super LpZ0;
.source "SourceFile"


# instance fields
.field public final A:I

.field public final z:Ljava/lang/Class;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/Class;I)V
    .locals 0

    invoke-direct {p0, p1}, LpZ0;-><init>(Landroid/content/Context;)V

    iput-object p2, p0, Le71;->z:Ljava/lang/Class;

    iput p3, p0, Le71;->A:I

    return-void
.end method


# virtual methods
.method public final a(IIILjava/lang/CharSequence;)LvZ0;
    .locals 2

    iget-object v0, p0, LpZ0;->f:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    add-int/lit8 v0, v0, 0x1

    iget v1, p0, Le71;->A:I

    if-gt v0, v1, :cond_0

    invoke-virtual {p0}, LpZ0;->w()V

    invoke-super {p0, p1, p2, p3, p4}, LpZ0;->a(IIILjava/lang/CharSequence;)LvZ0;

    move-result-object p1

    invoke-virtual {p0}, LpZ0;->v()V

    return-object p1

    :cond_0
    iget-object p1, p0, Le71;->z:Ljava/lang/Class;

    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    const-string p3, " is "

    const-string p4, ". Limit can be checked with "

    const-string v0, "Maximum number of items supported by "

    invoke-static {v0, p1, p3, v1, p4}, Lvk;->q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p3

    const-string p4, "#getMaxItemCount()"

    invoke-static {p1, p4, p3}, LLz;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public final addSubMenu(IIILjava/lang/CharSequence;)Landroid/view/SubMenu;
    .locals 0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    iget-object p2, p0, Le71;->z:Ljava/lang/Class;

    invoke-virtual {p2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p2

    const-string p3, " does not support submenus"

    invoke-virtual {p2, p3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
