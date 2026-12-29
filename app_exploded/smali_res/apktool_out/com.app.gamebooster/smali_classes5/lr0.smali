.class public final synthetic Llr0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lhl1;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lh11;

.field public final synthetic d:Lp7;

.field public final synthetic e:LcF;

.field public final synthetic f:F

.field public final synthetic g:LDz;

.field public final synthetic h:I

.field public final synthetic i:I


# direct methods
.method public synthetic constructor <init>(Lhl1;Ljava/lang/String;Lh11;Lp7;LcF;FLDz;II)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Llr0;->a:Lhl1;

    iput-object p2, p0, Llr0;->b:Ljava/lang/String;

    iput-object p3, p0, Llr0;->c:Lh11;

    iput-object p4, p0, Llr0;->d:Lp7;

    iput-object p5, p0, Llr0;->e:LcF;

    iput p6, p0, Llr0;->f:F

    iput-object p7, p0, Llr0;->g:LDz;

    iput p8, p0, Llr0;->h:I

    iput p9, p0, Llr0;->i:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    move-object v7, p1

    check-cast v7, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, Llr0;->h:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v8

    iget-object v0, p0, Llr0;->a:Lhl1;

    iget-object v1, p0, Llr0;->b:Ljava/lang/String;

    iget-object v2, p0, Llr0;->c:Lh11;

    iget-object v3, p0, Llr0;->d:Lp7;

    iget-object v4, p0, Llr0;->e:LcF;

    iget v5, p0, Llr0;->f:F

    iget-object v6, p0, Llr0;->g:LDz;

    iget v9, p0, Llr0;->i:I

    invoke-static/range {v0 .. v9}, LC90;->d(Lhl1;Ljava/lang/String;Lh11;Lp7;LcF;FLDz;LXB;II)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
