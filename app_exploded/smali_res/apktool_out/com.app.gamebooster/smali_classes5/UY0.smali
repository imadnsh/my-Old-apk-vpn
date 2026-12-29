.class public final LUY0;
.super Ljava/lang/Object;

# interfaces
.implements Lte0;


# instance fields
.field public final a:LVY0;

.field public final b:LG;

.field public final c:LD1;

.field public final d:I

.field public final e:I

.field public final f:LKu1;


# direct methods
.method public constructor <init>(LVY0;LG;LD1;IILKu1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LUY0;->a:LVY0;

    iput-object p2, p0, LUY0;->b:LG;

    iput-object p3, p0, LUY0;->c:LD1;

    iput p4, p0, LUY0;->d:I

    iput p5, p0, LUY0;->e:I

    iput-object p6, p0, LUY0;->f:LKu1;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 7

    iget-object v0, p0, LUY0;->a:LVY0;

    iget-object v0, v0, LVY0;->a:LBL0;

    iget-object v0, v0, LBL0;->a:Ljava/lang/Object;

    check-cast v0, LMR;

    iget-object v0, v0, LMR;->e:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, LBd;

    iget-object v2, p0, LUY0;->b:LG;

    iget-object v3, p0, LUY0;->c:LD1;

    iget v4, p0, LUY0;->d:I

    iget v5, p0, LUY0;->e:I

    iget-object v6, p0, LUY0;->f:LKu1;

    invoke-interface/range {v1 .. v6}, LLd;->m(LG;LD1;IILKu1;)Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method
