.class public final Lio/sentry/N0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/n0;


# static fields
.field public static final c:Ljava/nio/charset/Charset;


# instance fields
.field public final a:Lio/sentry/U2;

.field public final b:Ljava/util/HashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "UTF-8"

    invoke-static {v0}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    move-result-object v0

    sput-object v0, Lio/sentry/N0;->c:Ljava/nio/charset/Charset;

    return-void
.end method

.method public constructor <init>(Lio/sentry/U2;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/sentry/N0;->a:Lio/sentry/U2;

    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Lio/sentry/N0;->b:Ljava/util/HashMap;

    new-instance v0, Lio/sentry/clientreport/a;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, Lio/sentry/clientreport/a;-><init>(I)V

    const-class v1, Lio/sentry/protocol/a;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/f;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lio/sentry/f;-><init>(I)V

    const-class v1, Lio/sentry/g;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/clientreport/a;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, Lio/sentry/clientreport/a;-><init>(I)V

    const-class v1, Lio/sentry/protocol/d;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/clientreport/a;

    const/4 v1, 0x6

    invoke-direct {v0, v1}, Lio/sentry/clientreport/a;-><init>(I)V

    const-class v1, Lio/sentry/protocol/e;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/clientreport/a;

    const/4 v1, 0x7

    invoke-direct {v0, v1}, Lio/sentry/clientreport/a;-><init>(I)V

    const-class v1, Lio/sentry/protocol/DebugImage;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/clientreport/a;

    const/16 v1, 0x8

    invoke-direct {v0, v1}, Lio/sentry/clientreport/a;-><init>(I)V

    const-class v1, Lio/sentry/protocol/f;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/clientreport/a;

    const/16 v1, 0x9

    invoke-direct {v0, v1}, Lio/sentry/clientreport/a;-><init>(I)V

    const-class v1, Lio/sentry/protocol/h;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/clientreport/a;

    const/16 v1, 0xa

    invoke-direct {v0, v1}, Lio/sentry/clientreport/a;-><init>(I)V

    const-class v1, Lio/sentry/protocol/g;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/clientreport/a;

    const/16 v1, 0xc

    invoke-direct {v0, v1}, Lio/sentry/clientreport/a;-><init>(I)V

    const-class v1, Lio/sentry/protocol/k;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/clientreport/a;

    const/16 v1, 0xe

    invoke-direct {v0, v1}, Lio/sentry/clientreport/a;-><init>(I)V

    const-class v1, Lio/sentry/protocol/m;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/clientreport/a;

    const/16 v1, 0x1d

    invoke-direct {v0, v1}, Lio/sentry/clientreport/a;-><init>(I)V

    const-class v1, Lio/sentry/protocol/B;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/clientreport/a;

    const/16 v1, 0xf

    invoke-direct {v0, v1}, Lio/sentry/clientreport/a;-><init>(I)V

    const-class v1, Lio/sentry/protocol/n;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/clientreport/a;

    const/16 v1, 0x10

    invoke-direct {v0, v1}, Lio/sentry/clientreport/a;-><init>(I)V

    const-class v1, Lio/sentry/protocol/o;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/clientreport/a;

    const/16 v1, 0x11

    invoke-direct {v0, v1}, Lio/sentry/clientreport/a;-><init>(I)V

    const-class v1, Lio/sentry/protocol/p;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/clientreport/a;

    const/16 v1, 0x12

    invoke-direct {v0, v1}, Lio/sentry/clientreport/a;-><init>(I)V

    const-class v1, Lio/sentry/protocol/q;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/f;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lio/sentry/f;-><init>(I)V

    const-class v1, Lio/sentry/u1;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/f;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Lio/sentry/f;-><init>(I)V

    const-class v1, Lio/sentry/v1;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/f;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Lio/sentry/f;-><init>(I)V

    const-class v1, Lio/sentry/x1;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/f;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, Lio/sentry/f;-><init>(I)V

    const-class v1, Lio/sentry/y1;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/clientreport/a;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Lio/sentry/clientreport/a;-><init>(I)V

    const-class v1, Lio/sentry/profilemeasurements/a;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/clientreport/a;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Lio/sentry/clientreport/a;-><init>(I)V

    const-class v1, Lio/sentry/profilemeasurements/b;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/clientreport/a;

    const/16 v1, 0x13

    invoke-direct {v0, v1}, Lio/sentry/clientreport/a;-><init>(I)V

    const-class v1, Lio/sentry/protocol/r;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/f;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, Lio/sentry/f;-><init>(I)V

    const-class v1, Lio/sentry/C1;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/protocol/D;

    const/16 v1, 0x9

    invoke-direct {v0, v1}, Lio/sentry/protocol/D;-><init>(I)V

    const-class v1, Lio/sentry/rrweb/a;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/protocol/D;

    const/16 v1, 0xa

    invoke-direct {v0, v1}, Lio/sentry/protocol/D;-><init>(I)V

    const-class v1, Lio/sentry/rrweb/c;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/protocol/D;

    const/16 v1, 0xc

    invoke-direct {v0, v1}, Lio/sentry/protocol/D;-><init>(I)V

    const-class v1, Lio/sentry/rrweb/g;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/protocol/D;

    const/16 v1, 0xe

    invoke-direct {v0, v1}, Lio/sentry/protocol/D;-><init>(I)V

    const-class v1, Lio/sentry/rrweb/i;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/protocol/D;

    const/16 v1, 0x10

    invoke-direct {v0, v1}, Lio/sentry/protocol/D;-><init>(I)V

    const-class v1, Lio/sentry/rrweb/j;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/protocol/D;

    const/16 v1, 0x11

    invoke-direct {v0, v1}, Lio/sentry/protocol/D;-><init>(I)V

    const-class v1, Lio/sentry/rrweb/l;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/protocol/D;

    const/16 v1, 0x12

    invoke-direct {v0, v1}, Lio/sentry/protocol/D;-><init>(I)V

    const-class v1, Lio/sentry/rrweb/m;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/clientreport/a;

    const/16 v1, 0x14

    invoke-direct {v0, v1}, Lio/sentry/clientreport/a;-><init>(I)V

    const-class v1, Lio/sentry/protocol/t;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/clientreport/a;

    const/16 v1, 0x15

    invoke-direct {v0, v1}, Lio/sentry/clientreport/a;-><init>(I)V

    const-class v1, Lio/sentry/protocol/u;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/f;

    const/4 v1, 0x7

    invoke-direct {v0, v1}, Lio/sentry/f;-><init>(I)V

    const-class v1, Lio/sentry/d2;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/f;

    const/16 v1, 0x8

    invoke-direct {v0, v1}, Lio/sentry/f;-><init>(I)V

    const-class v1, Lio/sentry/j2;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/f;

    const/16 v1, 0x9

    invoke-direct {v0, v1}, Lio/sentry/f;-><init>(I)V

    const-class v1, Lio/sentry/k2;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/clientreport/a;

    const/16 v1, 0x16

    invoke-direct {v0, v1}, Lio/sentry/clientreport/a;-><init>(I)V

    const-class v1, Lio/sentry/protocol/v;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/f;

    const/16 v1, 0xa

    invoke-direct {v0, v1}, Lio/sentry/f;-><init>(I)V

    const-class v1, Lio/sentry/s2;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/f;

    const/16 v1, 0xb

    invoke-direct {v0, v1}, Lio/sentry/f;-><init>(I)V

    const-class v1, Lio/sentry/t2;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/f;

    const/16 v1, 0xc

    invoke-direct {v0, v1}, Lio/sentry/f;-><init>(I)V

    const-class v1, Lio/sentry/u2;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/f;

    const/16 v1, 0xf

    invoke-direct {v0, v1}, Lio/sentry/f;-><init>(I)V

    const-class v1, Lio/sentry/w2;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/f;

    const/16 v1, 0x12

    invoke-direct {v0, v1}, Lio/sentry/f;-><init>(I)V

    const-class v1, Lio/sentry/B2;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/clientreport/a;

    const/16 v1, 0x18

    invoke-direct {v0, v1}, Lio/sentry/clientreport/a;-><init>(I)V

    const-class v1, Lio/sentry/protocol/x;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/clientreport/a;

    const/16 v1, 0x19

    invoke-direct {v0, v1}, Lio/sentry/clientreport/a;-><init>(I)V

    const-class v1, Lio/sentry/protocol/y;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/f;

    const/16 v1, 0x13

    invoke-direct {v0, v1}, Lio/sentry/f;-><init>(I)V

    const-class v1, Lio/sentry/W2;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/clientreport/a;

    const/16 v1, 0x1a

    invoke-direct {v0, v1}, Lio/sentry/clientreport/a;-><init>(I)V

    const-class v1, Lio/sentry/protocol/z;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/clientreport/a;

    const/16 v1, 0x1b

    invoke-direct {v0, v1}, Lio/sentry/clientreport/a;-><init>(I)V

    const-class v1, Lio/sentry/protocol/A;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/clientreport/a;

    const/16 v1, 0x1c

    invoke-direct {v0, v1}, Lio/sentry/clientreport/a;-><init>(I)V

    const-class v1, Lio/sentry/protocol/C;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/f;

    const/4 v1, 0x6

    invoke-direct {v0, v1}, Lio/sentry/f;-><init>(I)V

    const-class v1, Lio/sentry/T1;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/protocol/D;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lio/sentry/protocol/D;-><init>(I)V

    const-class v1, Lio/sentry/protocol/E;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/protocol/D;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lio/sentry/protocol/D;-><init>(I)V

    const-class v1, Lio/sentry/protocol/F;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/f;

    const/16 v1, 0x15

    invoke-direct {v0, v1}, Lio/sentry/f;-><init>(I)V

    const-class v1, Lio/sentry/f3;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/f;

    const/16 v1, 0x16

    invoke-direct {v0, v1}, Lio/sentry/f;-><init>(I)V

    const-class v1, Lio/sentry/h3;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/f;

    const/16 v1, 0x17

    invoke-direct {v0, v1}, Lio/sentry/f;-><init>(I)V

    const-class v1, Lio/sentry/j3;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/f;

    const/16 v1, 0x18

    invoke-direct {v0, v1}, Lio/sentry/f;-><init>(I)V

    const-class v1, Lio/sentry/l3;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/protocol/D;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Lio/sentry/protocol/D;-><init>(I)V

    const-class v1, Lio/sentry/protocol/I;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/clientreport/a;

    const/16 v1, 0xd

    invoke-direct {v0, v1}, Lio/sentry/clientreport/a;-><init>(I)V

    const-class v1, Lio/sentry/protocol/l;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/f;

    const/16 v1, 0x1a

    invoke-direct {v0, v1}, Lio/sentry/f;-><init>(I)V

    const-class v1, Lio/sentry/s3;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/clientreport/a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lio/sentry/clientreport/a;-><init>(I)V

    const-class v1, Lio/sentry/clientreport/b;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/protocol/D;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, Lio/sentry/protocol/D;-><init>(I)V

    const-class v1, Lio/sentry/protocol/K;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lio/sentry/protocol/D;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Lio/sentry/protocol/D;-><init>(I)V

    const-class v1, Lio/sentry/protocol/J;

    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(Ljava/io/BufferedInputStream;)Lio/sentry/internal/debugmeta/c;
    .locals 3

    iget-object v0, p0, Lio/sentry/N0;->a:Lio/sentry/U2;

    :try_start_0
    invoke-virtual {v0}, Lio/sentry/U2;->getEnvelopeReader()Lio/sentry/X;

    move-result-object v1

    invoke-interface {v1, p1}, Lio/sentry/X;->a(Ljava/io/InputStream;)Lio/sentry/internal/debugmeta/c;

    move-result-object p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception p1

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v1, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v2, "Error deserializing envelope."

    invoke-interface {v0, v1, v2, p1}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 p1, 0x0

    return-object p1
.end method

.method public final b(Lio/sentry/internal/debugmeta/c;Ljava/io/OutputStream;)V
    .locals 7

    const-string v0, "\n"

    iget-object v1, p0, Lio/sentry/N0;->a:Lio/sentry/U2;

    const-string v2, "The SentryEnvelope object is required."

    invoke-static {p1, v2}, Lio/sentry/util/b;->t(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, Ljava/io/BufferedOutputStream;

    invoke-direct {v2, p2}, Ljava/io/BufferedOutputStream;-><init>(Ljava/io/OutputStream;)V

    new-instance v3, Ljava/io/BufferedWriter;

    new-instance v4, Ljava/io/OutputStreamWriter;

    sget-object v5, Lio/sentry/N0;->c:Ljava/nio/charset/Charset;

    invoke-direct {v4, v2, v5}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;Ljava/nio/charset/Charset;)V

    const/16 v2, 0x200

    invoke-direct {v3, v4, v2}, Ljava/io/BufferedWriter;-><init>(Ljava/io/Writer;I)V

    :try_start_0
    iget-object v2, p1, Lio/sentry/internal/debugmeta/c;->b:Ljava/lang/Object;

    check-cast v2, Lio/sentry/d2;

    new-instance v4, Lio/sentry/internal/debugmeta/c;

    invoke-virtual {v1}, Lio/sentry/U2;->getMaxDepth()I

    move-result v5

    invoke-direct {v4, v3, v5}, Lio/sentry/internal/debugmeta/c;-><init>(Ljava/io/Writer;I)V

    invoke-virtual {v1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v5

    invoke-virtual {v2, v4, v5}, Lio/sentry/d2;->serialize(Lio/sentry/p1;Lio/sentry/ILogger;)V

    invoke-virtual {v3, v0}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    iget-object p1, p1, Lio/sentry/internal/debugmeta/c;->c:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Iterable;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lio/sentry/i2;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    invoke-virtual {v2}, Lio/sentry/i2;->g()[B

    move-result-object v4

    iget-object v2, v2, Lio/sentry/i2;->a:Lio/sentry/j2;

    new-instance v5, Lio/sentry/internal/debugmeta/c;

    invoke-virtual {v1}, Lio/sentry/U2;->getMaxDepth()I

    move-result v6

    invoke-direct {v5, v3, v6}, Lio/sentry/internal/debugmeta/c;-><init>(Ljava/io/Writer;I)V

    invoke-virtual {v1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v6

    invoke-virtual {v2, v5, v6}, Lio/sentry/j2;->serialize(Lio/sentry/p1;Lio/sentry/ILogger;)V

    invoke-virtual {v3, v0}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    invoke-virtual {v3}, Ljava/io/Writer;->flush()V

    invoke-virtual {p2, v4}, Ljava/io/OutputStream;->write([B)V

    invoke-virtual {v3, v0}, Ljava/io/Writer;->write(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :catch_0
    move-exception v2

    :try_start_2
    invoke-virtual {v1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v4

    sget-object v5, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v6, "Failed to create envelope item. Dropping it."

    invoke-interface {v4, v5, v6, v2}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_0

    :cond_0
    invoke-virtual {v3}, Ljava/io/Writer;->flush()V

    return-void

    :goto_1
    invoke-virtual {v3}, Ljava/io/Writer;->flush()V

    throw p1
.end method

.method public final c(Ljava/lang/Object;Ljava/io/Writer;)V
    .locals 5

    const-string v0, "The entity is required."

    invoke-static {p1, v0}, Lio/sentry/util/b;->t(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lio/sentry/N0;->a:Lio/sentry/U2;

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v1

    sget-object v2, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    invoke-interface {v1, v2}, Lio/sentry/ILogger;->k(Lio/sentry/t2;)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Lio/sentry/U2;->isEnablePrettySerializationOutput()Z

    move-result v1

    invoke-virtual {p0, p1, v1}, Lio/sentry/N0;->f(Ljava/lang/Object;Z)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v3

    const-string v4, "Serializing object: %s"

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v3, v2, v4, v1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_0
    new-instance v1, Lio/sentry/internal/debugmeta/c;

    invoke-virtual {v0}, Lio/sentry/U2;->getMaxDepth()I

    move-result v2

    invoke-direct {v1, p2, v2}, Lio/sentry/internal/debugmeta/c;-><init>(Ljava/io/Writer;I)V

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    iget-object v2, v1, Lio/sentry/internal/debugmeta/c;->c:Ljava/lang/Object;

    check-cast v2, Ldm;

    invoke-virtual {v2, v1, v0, p1}, Ldm;->H(Lio/sentry/internal/debugmeta/c;Lio/sentry/ILogger;Ljava/lang/Object;)V

    invoke-virtual {p2}, Ljava/io/Writer;->flush()V

    return-void
.end method

.method public final d(Ljava/io/Reader;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Lio/sentry/N0;->a:Lio/sentry/U2;

    const/4 v1, 0x0

    :try_start_0
    new-instance v2, Lio/sentry/L0;

    invoke-direct {v2, p1}, Lio/sentry/L0;-><init>(Ljava/io/Reader;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    iget-object p1, p0, Lio/sentry/N0;->b:Ljava/util/HashMap;

    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lio/sentry/z0;

    if-eqz p1, :cond_0

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v3

    invoke-interface {p1, v2, v3}, Lio/sentry/z0;->a(Lio/sentry/o1;Lio/sentry/ILogger;)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_0
    :try_start_2
    invoke-virtual {v2}, Lio/sentry/L0;->close()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    return-object p1

    :catch_0
    move-exception p1

    goto :goto_4

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    :try_start_3
    invoke-virtual {p2}, Ljava/lang/Class;->isArray()Z

    move-result p1

    if-nez p1, :cond_2

    const-class p1, Ljava/util/Collection;

    invoke-virtual {p1, p2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result p1

    if-nez p1, :cond_2

    const-class p1, Ljava/lang/String;

    invoke-virtual {p1, p2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result p1

    if-nez p1, :cond_2

    const-class p1, Ljava/util/Map;

    invoke-virtual {p1, p2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    if-eqz p1, :cond_1

    goto :goto_1

    :cond_1
    :try_start_4
    invoke-virtual {v2}, Lio/sentry/L0;->close()V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    return-object v1

    :cond_2
    :goto_1
    :try_start_5
    invoke-virtual {v2}, Lio/sentry/L0;->c0()Ljava/lang/Object;

    move-result-object p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    goto :goto_0

    :goto_2
    :try_start_6
    invoke-virtual {v2}, Lio/sentry/L0;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    goto :goto_3

    :catchall_1
    move-exception p2

    :try_start_7
    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_3
    throw p1
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_0

    :goto_4
    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p2

    sget-object v0, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v2, "Error when deserializing"

    invoke-interface {p2, v0, v2, p1}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v1
.end method

.method public final e(Ljava/util/Map;)Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Lio/sentry/N0;->f(Ljava/lang/Object;Z)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final f(Ljava/lang/Object;Z)Ljava/lang/String;
    .locals 4

    new-instance v0, Ljava/io/StringWriter;

    invoke-direct {v0}, Ljava/io/StringWriter;-><init>()V

    new-instance v1, Lio/sentry/internal/debugmeta/c;

    iget-object v2, p0, Lio/sentry/N0;->a:Lio/sentry/U2;

    invoke-virtual {v2}, Lio/sentry/U2;->getMaxDepth()I

    move-result v3

    invoke-direct {v1, v0, v3}, Lio/sentry/internal/debugmeta/c;-><init>(Ljava/io/Writer;I)V

    if-eqz p2, :cond_0

    const-string p2, "\t"

    invoke-virtual {v1, p2}, Lio/sentry/internal/debugmeta/c;->q(Ljava/lang/String;)V

    :cond_0
    invoke-virtual {v2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p2

    iget-object v2, v1, Lio/sentry/internal/debugmeta/c;->c:Ljava/lang/Object;

    check-cast v2, Ldm;

    invoke-virtual {v2, v1, p2, p1}, Ldm;->H(Lio/sentry/internal/debugmeta/c;Lio/sentry/ILogger;Ljava/lang/Object;)V

    invoke-virtual {v0}, Ljava/io/StringWriter;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method
