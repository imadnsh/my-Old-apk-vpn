.class public final Lhe2;
.super Lge2;
.source "SourceFile"


# instance fields
.field public final synthetic a:Lbi;

.field public final synthetic b:Lie2;


# direct methods
.method public constructor <init>(Lie2;Lbi;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lhe2;->b:Lie2;

    iput-object p2, p0, Lhe2;->a:Lbi;

    return-void
.end method


# virtual methods
.method public final e(Lce2;)V
    .locals 2

    iget-object v0, p0, Lhe2;->b:Lie2;

    iget-object v0, v0, Lie2;->b:Landroid/view/ViewGroup;

    iget-object v1, p0, Lhe2;->a:Lbi;

    invoke-virtual {v1, v0}, LcU1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    invoke-virtual {p1, p0}, Lce2;->B(Lae2;)Lce2;

    return-void
.end method
