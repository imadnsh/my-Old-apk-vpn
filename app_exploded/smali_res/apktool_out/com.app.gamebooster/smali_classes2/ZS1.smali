.class public final LZS1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LYE;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:LOb;

.field public final c:Ljava/util/ArrayList;

.field public final d:LNb;

.field public final e:LNb;

.field public final f:LOb;

.field public final g:I

.field public final h:I

.field public final i:F

.field public final j:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;LOb;Ljava/util/ArrayList;LNb;LNb;LOb;IIFZ)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LZS1;->a:Ljava/lang/String;

    iput-object p2, p0, LZS1;->b:LOb;

    iput-object p3, p0, LZS1;->c:Ljava/util/ArrayList;

    iput-object p4, p0, LZS1;->d:LNb;

    iput-object p5, p0, LZS1;->e:LNb;

    iput-object p6, p0, LZS1;->f:LOb;

    iput p7, p0, LZS1;->g:I

    iput p8, p0, LZS1;->h:I

    iput p9, p0, LZS1;->i:F

    iput-boolean p10, p0, LZS1;->j:Z

    return-void
.end method


# virtual methods
.method public final a(LIU0;LuU0;Lym;)LEE;
    .locals 0

    new-instance p2, LG12;

    invoke-direct {p2, p1, p3, p0}, LG12;-><init>(LIU0;Lym;LZS1;)V

    return-object p2
.end method
