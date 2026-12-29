.class public final synthetic Lj40;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:F

.field public final synthetic d:F

.field public final synthetic e:F

.field public final synthetic f:F

.field public final synthetic g:F

.field public final synthetic h:F

.field public final synthetic i:F

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:LF92;

.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Landroid/content/Context;FFFFFFFLjava/lang/String;LF92;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lj40;->a:Ljava/lang/String;

    iput-object p2, p0, Lj40;->b:Landroid/content/Context;

    iput p3, p0, Lj40;->c:F

    iput p4, p0, Lj40;->d:F

    iput p5, p0, Lj40;->e:F

    iput p6, p0, Lj40;->f:F

    iput p7, p0, Lj40;->g:F

    iput p8, p0, Lj40;->h:F

    iput p9, p0, Lj40;->i:F

    iput-object p10, p0, Lj40;->j:Ljava/lang/String;

    iput-object p11, p0, Lj40;->k:LF92;

    iput p12, p0, Lj40;->l:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    move-object v11, p1

    check-cast v11, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, Lj40;->l:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v12

    iget-object v0, p0, Lj40;->a:Ljava/lang/String;

    iget-object v1, p0, Lj40;->b:Landroid/content/Context;

    iget v2, p0, Lj40;->c:F

    iget v3, p0, Lj40;->d:F

    iget v4, p0, Lj40;->e:F

    iget v5, p0, Lj40;->f:F

    iget v6, p0, Lj40;->g:F

    iget v7, p0, Lj40;->h:F

    iget v8, p0, Lj40;->i:F

    iget-object v9, p0, Lj40;->j:Ljava/lang/String;

    iget-object v10, p0, Lj40;->k:LF92;

    invoke-static/range {v0 .. v12}, Lr40;->h(Ljava/lang/String;Landroid/content/Context;FFFFFFFLjava/lang/String;LF92;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
