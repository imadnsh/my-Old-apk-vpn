.class public final synthetic Lci1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Ljj1;

.field public final synthetic b:Lgz2;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Lte0;

.field public final synthetic f:Lte0;

.field public final synthetic g:Lte0;

.field public final synthetic h:Lkotlin/jvm/functions/Function2;

.field public final synthetic i:Lte0;

.field public final synthetic j:Lkotlin/jvm/functions/Function1;

.field public final synthetic k:Lte0;


# direct methods
.method public synthetic constructor <init>(Ljj1;Lgz2;Ljava/lang/String;Ljava/lang/String;Lte0;Lte0;Lte0;Lkotlin/jvm/functions/Function2;Lte0;Lkotlin/jvm/functions/Function1;Lte0;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lci1;->a:Ljj1;

    iput-object p2, p0, Lci1;->b:Lgz2;

    iput-object p3, p0, Lci1;->c:Ljava/lang/String;

    iput-object p4, p0, Lci1;->d:Ljava/lang/String;

    iput-object p5, p0, Lci1;->e:Lte0;

    iput-object p6, p0, Lci1;->f:Lte0;

    iput-object p7, p0, Lci1;->g:Lte0;

    iput-object p8, p0, Lci1;->h:Lkotlin/jvm/functions/Function2;

    iput-object p9, p0, Lci1;->i:Lte0;

    iput-object p10, p0, Lci1;->j:Lkotlin/jvm/functions/Function1;

    iput-object p11, p0, Lci1;->k:Lte0;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    move-object v11, p1

    check-cast v11, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const p1, 0x6000001

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v12

    iget-object v0, p0, Lci1;->a:Ljj1;

    iget-object v1, p0, Lci1;->b:Lgz2;

    iget-object v2, p0, Lci1;->c:Ljava/lang/String;

    iget-object v3, p0, Lci1;->d:Ljava/lang/String;

    iget-object v4, p0, Lci1;->e:Lte0;

    iget-object v5, p0, Lci1;->f:Lte0;

    iget-object v6, p0, Lci1;->g:Lte0;

    iget-object v7, p0, Lci1;->h:Lkotlin/jvm/functions/Function2;

    iget-object v8, p0, Lci1;->i:Lte0;

    iget-object v9, p0, Lci1;->j:Lkotlin/jvm/functions/Function1;

    iget-object v10, p0, Lci1;->k:Lte0;

    invoke-static/range {v0 .. v12}, Ls81;->d(Ljj1;Lgz2;Ljava/lang/String;Ljava/lang/String;Lte0;Lte0;Lte0;Lkotlin/jvm/functions/Function2;Lte0;Lkotlin/jvm/functions/Function1;Lte0;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
