.class public abstract LMg2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final A:J

.field public static final B:J

.field public static final C:J

.field public static final D:Loc0;

.field public static final E:Lcg0;

.field public static final F:J

.field public static final G:J

.field public static final H:J

.field public static final I:Loc0;

.field public static final J:Lcg0;

.field public static final K:J

.field public static final L:J

.field public static final M:J

.field public static final N:Loc0;

.field public static final O:Lcg0;

.field public static final P:J

.field public static final Q:J

.field public static final R:J

.field public static final S:Loc0;

.field public static final T:Lcg0;

.field public static final U:J

.field public static final V:J

.field public static final W:J

.field public static final X:Loc0;

.field public static final Y:Lcg0;

.field public static final Z:J

.field public static final a:Lcg0;

.field public static final a0:J

.field public static final b:J

.field public static final b0:J

.field public static final c:J

.field public static final c0:Loc0;

.field public static final d:J

.field public static final d0:Lcg0;

.field public static final e:Loc0;

.field public static final e0:J

.field public static final f:Lcg0;

.field public static final f0:J

.field public static final g:J

.field public static final g0:J

.field public static final h:J

.field public static final h0:Loc0;

.field public static final i:J

.field public static final i0:Lcg0;

.field public static final j:Loc0;

.field public static final j0:J

.field public static final k:Lcg0;

.field public static final k0:J

.field public static final l:J

.field public static final l0:J

.field public static final m:J

.field public static final m0:Loc0;

.field public static final n:J

.field public static final n0:Lcg0;

.field public static final o:Loc0;

.field public static final o0:J

.field public static final p:Lcg0;

.field public static final p0:J

.field public static final q:J

.field public static final q0:J

.field public static final r:J

.field public static final r0:Loc0;

.field public static final s:J

.field public static final s0:Lcg0;

.field public static final t:Loc0;

.field public static final t0:J

.field public static final u:Lcg0;

.field public static final u0:J

.field public static final v:J

.field public static final v0:J

.field public static final w:J

.field public static final w0:Loc0;

.field public static final x:J

.field public static final y:Loc0;

.field public static final z:Lcg0;


# direct methods
.method static constructor <clinit>()V
    .locals 23

    sget-object v0, Lnh2;->a:Loc0;

    sget-object v0, LIb0;->b:Lcg0;

    sput-object v0, LMg2;->a:Lcg0;

    const-wide/high16 v1, 0x4038000000000000L    # 24.0

    invoke-static {v1, v2}, LyB2;->D(D)J

    move-result-wide v3

    sput-wide v3, LMg2;->b:J

    const/16 v3, 0x10

    invoke-static {v3}, LyB2;->E(I)J

    move-result-wide v4

    sput-wide v4, LMg2;->c:J

    const-wide/high16 v4, 0x3fe0000000000000L    # 0.5

    invoke-static {v4, v5}, LyB2;->D(D)J

    move-result-wide v6

    sput-wide v6, LMg2;->d:J

    sget-object v6, Lnh2;->b:Loc0;

    sput-object v6, LMg2;->e:Loc0;

    sput-object v0, LMg2;->f:Lcg0;

    const-wide/high16 v7, 0x4034000000000000L    # 20.0

    invoke-static {v7, v8}, LyB2;->D(D)J

    move-result-wide v9

    sput-wide v9, LMg2;->g:J

    const/16 v9, 0xe

    invoke-static {v9}, LyB2;->E(I)J

    move-result-wide v10

    sput-wide v10, LMg2;->h:J

    const-wide v10, 0x3fc999999999999aL    # 0.2

    invoke-static {v10, v11}, LyB2;->D(D)J

    move-result-wide v12

    sput-wide v12, LMg2;->i:J

    sput-object v6, LMg2;->j:Loc0;

    sput-object v0, LMg2;->k:Lcg0;

    const-wide/high16 v12, 0x4030000000000000L    # 16.0

    invoke-static {v12, v13}, LyB2;->D(D)J

    move-result-wide v14

    sput-wide v14, LMg2;->l:J

    const/16 v14, 0xc

    invoke-static {v14}, LyB2;->E(I)J

    move-result-wide v15

    sput-wide v15, LMg2;->m:J

    const-wide v15, 0x3fd999999999999aL    # 0.4

    invoke-static/range {v15 .. v16}, LyB2;->D(D)J

    move-result-wide v15

    sput-wide v15, LMg2;->n:J

    sput-object v6, LMg2;->o:Loc0;

    sput-object v0, LMg2;->p:Lcg0;

    const-wide/high16 v15, 0x4050000000000000L    # 64.0

    invoke-static/range {v15 .. v16}, LyB2;->D(D)J

    move-result-wide v15

    sput-wide v15, LMg2;->q:J

    const/16 v15, 0x39

    invoke-static {v15}, LyB2;->E(I)J

    move-result-wide v15

    sput-wide v15, LMg2;->r:J

    invoke-static {v10, v11}, LyB2;->D(D)J

    move-result-wide v15

    invoke-static/range {v15 .. v16}, LyB2;->l(J)V

    const-wide v17, 0xff00000000L

    move-wide/from16 v19, v1

    and-long v1, v15, v17

    invoke-static/range {v15 .. v16}, LM92;->c(J)F

    move-result v15

    neg-float v15, v15

    invoke-static {v15, v1, v2}, LyB2;->Q(FJ)J

    move-result-wide v1

    sput-wide v1, LMg2;->s:J

    sput-object v6, LMg2;->t:Loc0;

    sput-object v0, LMg2;->u:Lcg0;

    const-wide/high16 v1, 0x404a000000000000L    # 52.0

    invoke-static {v1, v2}, LyB2;->D(D)J

    move-result-wide v1

    sput-wide v1, LMg2;->v:J

    const/16 v1, 0x2d

    invoke-static {v1}, LyB2;->E(I)J

    move-result-wide v1

    sput-wide v1, LMg2;->w:J

    const-wide/16 v1, 0x0

    invoke-static {v1, v2}, LyB2;->D(D)J

    move-result-wide v15

    sput-wide v15, LMg2;->x:J

    sput-object v6, LMg2;->y:Loc0;

    sput-object v0, LMg2;->z:Lcg0;

    const-wide/high16 v15, 0x4046000000000000L    # 44.0

    invoke-static/range {v15 .. v16}, LyB2;->D(D)J

    move-result-wide v15

    sput-wide v15, LMg2;->A:J

    const/16 v15, 0x24

    invoke-static {v15}, LyB2;->E(I)J

    move-result-wide v15

    sput-wide v15, LMg2;->B:J

    invoke-static {v1, v2}, LyB2;->D(D)J

    move-result-wide v15

    sput-wide v15, LMg2;->C:J

    sput-object v6, LMg2;->D:Loc0;

    sput-object v0, LMg2;->E:Lcg0;

    const-wide/high16 v15, 0x4044000000000000L    # 40.0

    invoke-static/range {v15 .. v16}, LyB2;->D(D)J

    move-result-wide v15

    sput-wide v15, LMg2;->F:J

    const/16 v15, 0x20

    invoke-static {v15}, LyB2;->E(I)J

    move-result-wide v15

    sput-wide v15, LMg2;->G:J

    invoke-static {v1, v2}, LyB2;->D(D)J

    move-result-wide v15

    sput-wide v15, LMg2;->H:J

    sput-object v6, LMg2;->I:Loc0;

    sput-object v0, LMg2;->J:Lcg0;

    const-wide/high16 v15, 0x4042000000000000L    # 36.0

    invoke-static/range {v15 .. v16}, LyB2;->D(D)J

    move-result-wide v15

    sput-wide v15, LMg2;->K:J

    const/16 v15, 0x1c

    invoke-static {v15}, LyB2;->E(I)J

    move-result-wide v15

    sput-wide v15, LMg2;->L:J

    invoke-static {v1, v2}, LyB2;->D(D)J

    move-result-wide v15

    sput-wide v15, LMg2;->M:J

    sput-object v6, LMg2;->N:Loc0;

    sput-object v0, LMg2;->O:Lcg0;

    const-wide/high16 v15, 0x4040000000000000L    # 32.0

    invoke-static/range {v15 .. v16}, LyB2;->D(D)J

    move-result-wide v15

    sput-wide v15, LMg2;->P:J

    const/16 v15, 0x18

    invoke-static {v15}, LyB2;->E(I)J

    move-result-wide v15

    sput-wide v15, LMg2;->Q:J

    invoke-static {v1, v2}, LyB2;->D(D)J

    move-result-wide v15

    sput-wide v15, LMg2;->R:J

    sput-object v6, LMg2;->S:Loc0;

    sput-object v0, LMg2;->T:Lcg0;

    invoke-static {v7, v8}, LyB2;->D(D)J

    move-result-wide v15

    sput-wide v15, LMg2;->U:J

    invoke-static {v9}, LyB2;->E(I)J

    move-result-wide v15

    sput-wide v15, LMg2;->V:J

    const-wide v15, 0x3fb999999999999aL    # 0.1

    invoke-static/range {v15 .. v16}, LyB2;->D(D)J

    move-result-wide v17

    sput-wide v17, LMg2;->W:J

    sget-object v17, Lnh2;->a:Loc0;

    sput-object v17, LMg2;->X:Loc0;

    sput-object v0, LMg2;->Y:Lcg0;

    invoke-static {v12, v13}, LyB2;->D(D)J

    move-result-wide v21

    sput-wide v21, LMg2;->Z:J

    invoke-static {v14}, LyB2;->E(I)J

    move-result-wide v21

    sput-wide v21, LMg2;->a0:J

    invoke-static {v4, v5}, LyB2;->D(D)J

    move-result-wide v21

    sput-wide v21, LMg2;->b0:J

    sput-object v17, LMg2;->c0:Loc0;

    sput-object v0, LMg2;->d0:Lcg0;

    invoke-static {v12, v13}, LyB2;->D(D)J

    move-result-wide v12

    sput-wide v12, LMg2;->e0:J

    const/16 v12, 0xb

    invoke-static {v12}, LyB2;->E(I)J

    move-result-wide v12

    sput-wide v12, LMg2;->f0:J

    invoke-static {v4, v5}, LyB2;->D(D)J

    move-result-wide v4

    sput-wide v4, LMg2;->g0:J

    sput-object v17, LMg2;->h0:Loc0;

    sput-object v0, LMg2;->i0:Lcg0;

    const-wide/high16 v4, 0x403c000000000000L    # 28.0

    invoke-static {v4, v5}, LyB2;->D(D)J

    move-result-wide v4

    sput-wide v4, LMg2;->j0:J

    const/16 v4, 0x16

    invoke-static {v4}, LyB2;->E(I)J

    move-result-wide v4

    sput-wide v4, LMg2;->k0:J

    invoke-static {v1, v2}, LyB2;->D(D)J

    move-result-wide v1

    sput-wide v1, LMg2;->l0:J

    sput-object v6, LMg2;->m0:Loc0;

    sput-object v0, LMg2;->n0:Lcg0;

    invoke-static/range {v19 .. v20}, LyB2;->D(D)J

    move-result-wide v1

    sput-wide v1, LMg2;->o0:J

    invoke-static {v3}, LyB2;->E(I)J

    move-result-wide v1

    sput-wide v1, LMg2;->p0:J

    invoke-static {v10, v11}, LyB2;->D(D)J

    move-result-wide v1

    sput-wide v1, LMg2;->q0:J

    sput-object v17, LMg2;->r0:Loc0;

    sput-object v0, LMg2;->s0:Lcg0;

    invoke-static {v7, v8}, LyB2;->D(D)J

    move-result-wide v0

    sput-wide v0, LMg2;->t0:J

    invoke-static {v9}, LyB2;->E(I)J

    move-result-wide v0

    sput-wide v0, LMg2;->u0:J

    invoke-static/range {v15 .. v16}, LyB2;->D(D)J

    move-result-wide v0

    sput-wide v0, LMg2;->v0:J

    sput-object v17, LMg2;->w0:Loc0;

    return-void
.end method
