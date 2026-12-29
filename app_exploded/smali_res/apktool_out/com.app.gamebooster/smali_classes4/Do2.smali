.class public final LDo2;
.super LPk1;
.source "SourceFile"


# instance fields
.field public final synthetic e:LGo2;


# direct methods
.method public constructor <init>(LGo2;)V
    .locals 0

    iput-object p1, p0, LDo2;->e:LGo2;

    invoke-direct {p0}, Landroidx/recyclerview/widget/u;-><init>()V

    return-void
.end method


# virtual methods
.method public final c(Landroidx/recyclerview/widget/l;)Landroid/view/View;
    .locals 1

    iget-object v0, p0, LDo2;->e:LGo2;

    iget-object v0, v0, LGo2;->n:LO5;

    iget-object v0, v0, LO5;->b:Ljava/lang/Object;

    invoke-super {p0, p1}, LPk1;->c(Landroidx/recyclerview/widget/l;)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method
