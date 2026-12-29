.class public final LI41;
.super LB41;
.source "SourceFile"


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:I


# direct methods
.method public constructor <init>(ILjava/lang/String;I)V
    .locals 0

    iput p1, p0, LI41;->b:I

    iput-object p2, p0, LI41;->c:Ljava/lang/String;

    iput p3, p0, LI41;->d:I

    invoke-direct {p0}, LB41;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(LL41;)V
    .locals 3

    const-string v0, "animatedNodesManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LI41;->c:Ljava/lang/String;

    iget v1, p0, LI41;->d:I

    iget v2, p0, LI41;->b:I

    invoke-virtual {p1, v2, v1, v0}, LL41;->l(IILjava/lang/String;)V

    return-void
.end method
