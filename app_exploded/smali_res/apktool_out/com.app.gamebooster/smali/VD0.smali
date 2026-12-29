.class public final LVD0;
.super Ljava/lang/Object;

# interfaces
.implements Lte0;


# instance fields
.field public final a:Lmt;

.field public final b:I


# direct methods
.method public constructor <init>(Lmt;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LVD0;->a:Lmt;

    iput p2, p0, LVD0;->b:I

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    iget v0, p0, LVD0;->b:I

    iget-object v1, p0, LVD0;->a:Lmt;

    invoke-interface {v1}, Lkt;->z()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    const-string v1, "get(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lsl1;

    return-object v0
.end method
