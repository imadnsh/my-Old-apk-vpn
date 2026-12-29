.class public final LW6;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:F

.field public final synthetic j:F

.field public final synthetic k:LwB;


# direct methods
.method public constructor <init>(FFLwB;I)V
    .locals 0

    iput p1, p0, LW6;->i:F

    iput p2, p0, LW6;->j:F

    iput-object p3, p0, LW6;->k:LwB;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    const/16 p2, 0x1b7

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    iget v0, p0, LW6;->i:F

    iget v1, p0, LW6;->j:F

    iget-object v2, p0, LW6;->k:LwB;

    invoke-static {v0, v1, v2, p1, p2}, Ld7;->b(FFLwB;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
