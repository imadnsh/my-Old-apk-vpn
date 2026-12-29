.class public final synthetic Lin;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lwd;

.field public final synthetic b:Lh11;

.field public final synthetic c:LF92;

.field public final synthetic d:Lkotlin/jvm/functions/Function1;

.field public final synthetic e:I

.field public final synthetic f:Z

.field public final synthetic g:I

.field public final synthetic h:I

.field public final synthetic i:Ljava/util/Map;

.field public final synthetic j:LW62;

.field public final synthetic k:I

.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(Lwd;Lh11;LF92;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;LW62;II)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lin;->a:Lwd;

    iput-object p2, p0, Lin;->b:Lh11;

    iput-object p3, p0, Lin;->c:LF92;

    iput-object p4, p0, Lin;->d:Lkotlin/jvm/functions/Function1;

    iput p5, p0, Lin;->e:I

    iput-boolean p6, p0, Lin;->f:Z

    iput p7, p0, Lin;->g:I

    iput p8, p0, Lin;->h:I

    iput-object p9, p0, Lin;->i:Ljava/util/Map;

    iput-object p10, p0, Lin;->j:LW62;

    iput p11, p0, Lin;->k:I

    iput p12, p0, Lin;->l:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    move-object v10, p1

    check-cast v10, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, Lin;->k:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v11

    iget-object v0, p0, Lin;->a:Lwd;

    iget-object v1, p0, Lin;->b:Lh11;

    iget-object v2, p0, Lin;->c:LF92;

    iget-object v3, p0, Lin;->d:Lkotlin/jvm/functions/Function1;

    iget v4, p0, Lin;->e:I

    iget-boolean v5, p0, Lin;->f:Z

    iget v6, p0, Lin;->g:I

    iget v7, p0, Lin;->h:I

    iget-object v8, p0, Lin;->i:Ljava/util/Map;

    iget-object v9, p0, Lin;->j:LW62;

    iget v12, p0, Lin;->l:I

    invoke-static/range {v0 .. v12}, LUv2;->b(Lwd;Lh11;LF92;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;LW62;LXB;II)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
