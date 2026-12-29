.class public final synthetic Lgn;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lh11;

.field public final synthetic b:Lwd;

.field public final synthetic c:Lkotlin/jvm/functions/Function1;

.field public final synthetic d:Z

.field public final synthetic e:Ljava/util/Map;

.field public final synthetic f:LF92;

.field public final synthetic g:I

.field public final synthetic h:I

.field public final synthetic i:LHb0;

.field public final synthetic j:Lkotlin/jvm/functions/Function1;

.field public final synthetic k:LW62;

.field public final synthetic l:I

.field public final synthetic m:I


# direct methods
.method public synthetic constructor <init>(Lh11;Lwd;Lkotlin/jvm/functions/Function1;ZLjava/util/Map;LF92;IILHb0;Lkotlin/jvm/functions/Function1;LW62;II)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lgn;->a:Lh11;

    iput-object p2, p0, Lgn;->b:Lwd;

    iput-object p3, p0, Lgn;->c:Lkotlin/jvm/functions/Function1;

    iput-boolean p4, p0, Lgn;->d:Z

    iput-object p5, p0, Lgn;->e:Ljava/util/Map;

    iput-object p6, p0, Lgn;->f:LF92;

    iput p7, p0, Lgn;->g:I

    iput p8, p0, Lgn;->h:I

    iput-object p9, p0, Lgn;->i:LHb0;

    iput-object p10, p0, Lgn;->j:Lkotlin/jvm/functions/Function1;

    iput-object p11, p0, Lgn;->k:LW62;

    iput p12, p0, Lgn;->l:I

    iput p13, p0, Lgn;->m:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    move-object v11, p1

    check-cast v11, LXB;

    move-object/from16 p1, p2

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, Lgn;->l:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v12

    iget p1, p0, Lgn;->m:I

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v13

    iget-object v0, p0, Lgn;->a:Lh11;

    iget-object v1, p0, Lgn;->b:Lwd;

    iget-object v2, p0, Lgn;->c:Lkotlin/jvm/functions/Function1;

    iget-boolean v3, p0, Lgn;->d:Z

    iget-object v4, p0, Lgn;->e:Ljava/util/Map;

    iget-object v5, p0, Lgn;->f:LF92;

    iget v6, p0, Lgn;->g:I

    iget v7, p0, Lgn;->h:I

    iget-object v8, p0, Lgn;->i:LHb0;

    iget-object v9, p0, Lgn;->j:Lkotlin/jvm/functions/Function1;

    iget-object v10, p0, Lgn;->k:LW62;

    invoke-static/range {v0 .. v13}, LUv2;->e(Lh11;Lwd;Lkotlin/jvm/functions/Function1;ZLjava/util/Map;LF92;IILHb0;Lkotlin/jvm/functions/Function1;LW62;LXB;II)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
