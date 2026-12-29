.class public final Ljq1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LYE;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:I

.field public final c:LOb;

.field public final d:LVb;

.field public final e:LOb;

.field public final f:LOb;

.field public final g:LOb;

.field public final h:LOb;

.field public final i:LOb;

.field public final j:Z

.field public final k:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;ILOb;LVb;LOb;LOb;LOb;LOb;LOb;ZZ)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ljq1;->a:Ljava/lang/String;

    iput p2, p0, Ljq1;->b:I

    iput-object p3, p0, Ljq1;->c:LOb;

    iput-object p4, p0, Ljq1;->d:LVb;

    iput-object p5, p0, Ljq1;->e:LOb;

    iput-object p6, p0, Ljq1;->f:LOb;

    iput-object p7, p0, Ljq1;->g:LOb;

    iput-object p8, p0, Ljq1;->h:LOb;

    iput-object p9, p0, Ljq1;->i:LOb;

    iput-boolean p10, p0, Ljq1;->j:Z

    iput-boolean p11, p0, Ljq1;->k:Z

    return-void
.end method


# virtual methods
.method public final a(LIU0;LuU0;Lym;)LEE;
    .locals 0

    new-instance p2, Liq1;

    invoke-direct {p2, p1, p3, p0}, Liq1;-><init>(LIU0;Lym;Ljq1;)V

    return-object p2
.end method
