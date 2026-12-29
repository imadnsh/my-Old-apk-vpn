.class public final Lli0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LYE;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:I

.field public final c:LNb;

.field public final d:LNb;

.field public final e:LNb;

.field public final f:LNb;

.field public final g:LOb;

.field public final h:I

.field public final i:I

.field public final j:F

.field public final k:Ljava/util/ArrayList;

.field public final l:LOb;

.field public final m:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;ILNb;LNb;LNb;LNb;LOb;IIFLjava/util/ArrayList;LOb;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lli0;->a:Ljava/lang/String;

    iput p2, p0, Lli0;->b:I

    iput-object p3, p0, Lli0;->c:LNb;

    iput-object p4, p0, Lli0;->d:LNb;

    iput-object p5, p0, Lli0;->e:LNb;

    iput-object p6, p0, Lli0;->f:LNb;

    iput-object p7, p0, Lli0;->g:LOb;

    iput p8, p0, Lli0;->h:I

    iput p9, p0, Lli0;->i:I

    iput p10, p0, Lli0;->j:F

    iput-object p11, p0, Lli0;->k:Ljava/util/ArrayList;

    iput-object p12, p0, Lli0;->l:LOb;

    iput-boolean p13, p0, Lli0;->m:Z

    return-void
.end method


# virtual methods
.method public final a(LIU0;LuU0;Lym;)LEE;
    .locals 0

    new-instance p2, Lmi0;

    invoke-direct {p2, p1, p3, p0}, Lmi0;-><init>(LIU0;Lym;Lli0;)V

    return-object p2
.end method
